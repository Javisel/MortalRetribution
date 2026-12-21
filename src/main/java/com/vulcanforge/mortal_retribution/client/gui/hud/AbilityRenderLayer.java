package com.vulcanforge.mortal_retribution.client.gui.hud;

import com.cyberday1.neoorigins.client.ClientOriginState;
import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.client.gui.SpellRenderer;
import com.vulcanforge.mortal_retribution.common.classes.PlayerClass;
import com.vulcanforge.mortal_retribution.common.classes.CastResource;
import com.vulcanforge.mortal_retribution.common.entities.player.PlayerData;
import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import com.vulcanforge.mortal_retribution.common.registration.AttributeRegistration;
import com.vulcanforge.mortal_retribution.common.registration.ClassRegistration;
import com.vulcanforge.mortal_retribution.common.registration.SpellRegistration;
import com.vulcanforge.mortal_retribution.common.spells.Spell;
import com.vulcanforge.mortal_retribution.common.spells.SpellSlot;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.gui.GuiLayer;

public class AbilityRenderLayer implements GuiLayer {

    public static final Identifier ABILITY_BAR_TEXTURES = Identifier.fromNamespaceAndPath(MortalRetribution.MODID,"textures/gui/ability_bar.png");



    Minecraft minecraft = Minecraft.getInstance();
    @Override
    public void render(GuiGraphicsExtractor guiGraphics, DeltaTracker deltaTracker) {

        Identifier origin = ClientOriginState.getOrigin(Identifier.fromNamespaceAndPath("neoorigins","class"));
        

        PlayerClass c = null;
        if (origin != null) {
            if (ClassRegistration.CLASS_REGISTRY.get(origin).isPresent()) {
                c = ClassRegistration.CLASS_REGISTRY.get(origin).get().value();

            }
        }

        if (minecraft.options.hideGui) {return;}
       guiGraphics.text(minecraft.font,"MORTAL RETRIBUTION IN-DEV",0,0,0xFFFFFFFF, false);

        int y = guiGraphics.guiHeight() - 22;

        if (c!= null && c.castResource == CastResource.MANA) {

            y=y-10;
            renderManaBar(guiGraphics, deltaTracker, 0, guiGraphics.guiHeight()-10);
        }

        PlayerData data = minecraft.player.getData(AttachmentRegistration.PLAYER_DATA);




        for (int i = 1; i<4;i++) {
            int x = i*22;


   guiGraphics.blit(

                    RenderPipelines.GUI_TEXTURED,

                    ABILITY_BAR_TEXTURES,

                    (int) x + 2, (int) y + 1,

                    20, 7,

                    20,

                    20,

                    256, 256

            );



            Identifier id = data.loadedSpells().get(SpellSlot.BY_ID.apply(i));




            if (id != null) {
                Spell spell = SpellRegistration.SPELL_REGISTRY.get(id).get().value();
                SpellRenderer.render(spell, guiGraphics, x + 4, y + 3, deltaTracker);
                SpellRenderer.renderCooldownOverlay(spell, guiGraphics, x + 4, y + 3, deltaTracker);
                SpellRenderer.renderCooldownText(spell,guiGraphics,x+12,y+8);
                SpellRenderer.renderCostText(spell,guiGraphics,x+19,y+3);
                SpellRenderer.renderChargeText(spell,guiGraphics,x+5,y+16);
            }
        }


    }



public void renderManaBar(GuiGraphicsExtractor guiGraphics, DeltaTracker deltaTracker,int x, int y) {

        Player player = minecraft.player;
    guiGraphics.blit(

            RenderPipelines.GUI_TEXTURED,

            ABILITY_BAR_TEXTURES,

            (int) x, (int) y,

            0, 29,

            96,

            6,

            256, 256

    );
    guiGraphics.blit(

            RenderPipelines.GUI_TEXTURED,

            ABILITY_BAR_TEXTURES,

            (int) x+1, (int) y+1,

            1F, 35,

            (int) (96 * (player.getData(AttachmentRegistration.PLAYER_DATA).resourceamount() / player.getAttributeValue(AttributeRegistration.MAXIMUM_MANA))),

            6,

            256, 256

    );
}






}
