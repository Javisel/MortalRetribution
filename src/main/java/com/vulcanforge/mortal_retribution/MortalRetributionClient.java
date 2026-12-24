package com.vulcanforge.mortal_retribution;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.enums.PlayState;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.jetbrains.annotations.Nullable;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = MortalRetribution.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = MortalRetribution.MODID, value = Dist.CLIENT)
public class MortalRetributionClient {
    public static final   Identifier ANIMATION_LAYER_ID = Identifier.parse(MortalRetribution.MODID);

    public static final Identifier DAMAGE_ICON_ATLAS_PNG = MortalRetribution.id("textures/atlas/damage_icons.png");
    public static final Identifier DAMAGE_ICON_ATLAS = MortalRetribution.id("damage_icons");

    public MortalRetributionClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);


        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(ANIMATION_LAYER_ID, 1500,
                player -> new PlayerAnimationController(player,
                        (controller, state, animSetter) -> PlayState.STOP
                )
        );




    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {


    }
}
