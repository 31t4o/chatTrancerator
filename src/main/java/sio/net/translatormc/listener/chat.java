package sio.net.translatormc.listener;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import sio.net.translatormc.TranslateImageButton;
import sio.net.translatormc.TranslatorMC;
import sio.net.translatormc.screen.TranslationUI;

@Mod.EventBusSubscriber(modid = TranslatorMC.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class chat {
         
    @SubscribeEvent
    public static void onChatInit(ScreenEvent.Init.Post event){
        if (!(event.getScreen() instanceof ChatScreen chat)) return;
        int x = 2;
        int y = chat.height - 35;

        int boxX = 20;
        int boxY = 20;

        Button translateButton = new TranslateImageButton(
            x, y,
            boxX, boxY,
            0, 0,
            20, 20,
            ResourceLocation.fromNamespaceAndPath(TranslatorMC.MODID, "textures/gui/translate_icon.png"),
            btn -> Minecraft.getInstance().setScreen(new TranslationUI())
            );
        Button settingButton = new TranslateImageButton(
            x + boxX + 5, y,
            boxX, boxY,
            0, 0,
            20, 20,
            ResourceLocation.fromNamespaceAndPath(TranslatorMC.MODID, "textures/gui/translate_icon.png"),
            btn -> Minecraft.getInstance().setScreen(new TranslationUI())
            );
    
        event.addListener(translateButton);
        event.addListener(settingButton);
    }
}
    
