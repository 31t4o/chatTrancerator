package sio.net.translatormc.listener;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import sio.net.translatormc.TranslatorMC;
import sio.net.translatormc.screen.TranslationUI;

@Mod.EventBusSubscriber(modid = TranslatorMC.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class chat {

    private static final WidgetSprites TRANSLATE_ICON = new WidgetSprites(
        ResourceLocation.fromNamespaceAndPath("translatormc", "textures/gui/translate_icon"),
        ResourceLocation.fromNamespaceAndPath("translatormc", "textures/gui/translate_icon"));
    private static final WidgetSprites SETTING_ICON = new WidgetSprites(
        ResourceLocation.fromNamespaceAndPath("translatormc", "textures/gui/translate_icon"),
        ResourceLocation.fromNamespaceAndPath("translatormc", "textures/gui/translate_icon"));
         
    @SubscribeEvent
    public static void onChatInit(ScreenEvent.Init.Post event){
        if (!(event.getScreen() instanceof ChatScreen chat)) return;
        int x = 2;
        int y = chat.height - 35;

        int boxX = 20;
        int boxY = 20;

        ImageButton translateButton = new ImageButton(x, y, boxX, boxY, TRANSLATE_ICON,
            btn -> Minecraft.getInstance().setScreen(new TranslationUI())
        );
        ImageButton settingButton = new ImageButton(x + boxX + 2, y, boxX, boxY, SETTING_ICON,
            btn -> Minecraft.getInstance().setScreen(new TranslationUI())
        );
    
        event.addListener(translateButton);
        event.addListener(settingButton);
    }
}
    
