package com.vulcanforge.mortal_retribution.common.spells;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

import java.util.ArrayList;
import java.util.List;

public class SpellUtilities {


    public static ArrayList<Entity> getEntitiesInBox(Level level, Vec3 start, Vec3 look, float width, float height, float length, boolean respectWalls) {

        ArrayList<Entity> result = new ArrayList<>();
        if (level == null || length <= 0f) {
            return result;
        }

        Vec3 forward = look.normalize();
        Vec3 worldUp = Math.abs(forward.y) > 0.999 ? new Vec3(0, 0, 1) : new Vec3(0, 1, 0);
        Vec3 right = forward.cross(worldUp).normalize();
        Vec3 up = right.cross(forward).normalize();

        double effectiveLength = length;
        Vec3 end = start.add(forward.scale(length));

         if (respectWalls) {
            BlockHitResult blockHit = level.clip(new ClipContext(
                    start,
                    end,
                    ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.NONE,
                    CollisionContext.empty()
            ));
            if (blockHit.getType() == HitResult.Type.BLOCK) {
                end = blockHit.getLocation();
                effectiveLength = Math.max(0.0, end.subtract(start).dot(forward));
            }
        }

        double halfWidth = width * 0.5;
        double halfHeight = height * 0.5;
        Vec3 boxCenter = start.add(forward.scale(effectiveLength * 0.5));

         double maxHalfExtent = Math.max(effectiveLength * 0.5, Math.max(halfWidth, halfHeight)) + 1.0;
        AABB broadphase = AABB.ofSize(boxCenter, maxHalfExtent * 2.0, maxHalfExtent * 2.0, maxHalfExtent * 2.0);

        List<Entity> candidates = level.getEntitiesOfClass(Entity.class, broadphase, Entity::isAlive);

         for (Entity entity : candidates) {
            AABB entityBox = entity.getBoundingBox();
            if (!intersectsOrientedBox(entityBox, boxCenter, forward, right, up, effectiveLength * 0.5, halfWidth, halfHeight)) {
                continue;
            }

            if (respectWalls) {
                Vec3 targetPoint = entityBox.getCenter();
                BlockHitResult los = level.clip(new ClipContext(
                        start,
                        targetPoint,
                        ClipContext.Block.COLLIDER,
                        ClipContext.Fluid.NONE,
                        entity
                ));
                if (los.getType() == HitResult.Type.BLOCK) {
                    continue;
                }
            }

            result.add(entity);
        }

        return result;
    }

    private static boolean intersectsOrientedBox(
            AABB box,
            Vec3 boxCenter,
            Vec3 forward,
            Vec3 right,
            Vec3 up,
            double halfLength,
            double halfWidth,
            double halfHeight
    ) {
         Vec3 relCenter = box.getCenter().subtract(boxCenter);
        double localForward = clamp(relCenter.dot(forward), -halfLength, halfLength);
        double localRight = clamp(relCenter.dot(right), -halfWidth, halfWidth);
        double localUp = clamp(relCenter.dot(up), -halfHeight, halfHeight);

        Vec3 closestInBox = boxCenter
                .add(forward.scale(localForward))
                .add(right.scale(localRight))
                .add(up.scale(localUp));

         double extentX = (box.maxX - box.minX) * 0.5;
        double extentY = (box.maxY - box.minY) * 0.5;
        double extentZ = (box.maxZ - box.minZ) * 0.5;
        double projectedRadius = Math.max(extentX, Math.max(extentY, extentZ)) * 0.75;

        Vec3 delta = closestInBox.subtract(box.getCenter());
        return delta.lengthSqr() <= projectedRadius * projectedRadius
                || box.contains(closestInBox);
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    public static ArrayList<Entity> getLivingEntitiesInCone(
            Level level,
            Vec3 start,
            Vec3 look,
            double range,
            double coneAngleDegrees,
            boolean respectWalls
    ) {
        ArrayList<Entity> result = new ArrayList<>();
        if (level == null || range <= 0.0) {
            return result;
        }

        Vec3 forward = look.normalize();
        double effectiveRange = range;
        Vec3 end = start.add(forward.scale(range));

        // 1. Optional wall clamp along the center ray
        if (respectWalls) {
            BlockHitResult blockHit = level.clip(new ClipContext(
                    start,
                    end,
                    ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.NONE,
                    CollisionContext.empty()
            ));
            if (blockHit.getType() == HitResult.Type.BLOCK) {
                effectiveRange = Math.max(0.0, blockHit.getLocation().distanceTo(start));
            }
        }

        // 2. Broadphase AABB covering the cone's max reach
        AABB broadphase = AABB.ofSize(start, effectiveRange * 2.0, effectiveRange * 2.0, effectiveRange * 2.0);
        List<Entity> candidates = level.getEntitiesOfClass(
                Entity.class,
                broadphase,
                Entity::isAlive
        );

        double cosThreshold = Math.cos(Math.toRadians(coneAngleDegrees * 0.5));
        double maxRangeSq = effectiveRange * effectiveRange;

        // 3. Distance, angle, and optional line-of-sight checks
        for (Entity entity : candidates) {
            AABB box = entity.getBoundingBox();
            Vec3 closestPoint = closestPointOnAABB(start, box);
            Vec3 toPoint = closestPoint.subtract(start);
            double distSq = toPoint.lengthSqr();

            if (distSq > maxRangeSq) {
                continue;
            }

            // Allow point-blank hits (e.g. a mob clipping inside eye position)
            if (distSq > 1.0e-6) {
                Vec3 dir = toPoint.scale(1.0 / Math.sqrt(distSq));
                if (dir.dot(forward) < cosThreshold) {
                    continue;
                }
            }

            if (respectWalls) {
                Vec3 targetEye = entity.getEyePosition();
                BlockHitResult los = level.clip(new ClipContext(
                        start,
                        targetEye,
                        ClipContext.Block.COLLIDER,
                        ClipContext.Fluid.NONE,
                        CollisionContext.of(entity)
                ));
                if (los.getType() == HitResult.Type.BLOCK) {
                    continue;
                }
            }

            result.add(entity);
        }

        return result;
    }

    private static Vec3 closestPointOnAABB(Vec3 point, AABB box) {
        double x = Math.max(box.minX, Math.min(point.x, box.maxX));
        double y = Math.max(box.minY, Math.min(point.y, box.maxY));
        double z = Math.max(box.minZ, Math.min(point.z, box.maxZ));
        return new Vec3(x, y, z);
    }







}
