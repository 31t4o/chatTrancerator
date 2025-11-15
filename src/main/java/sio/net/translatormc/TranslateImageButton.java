package sio.net.translatormc;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class TranslateImageButton extends Button {
    private final ResourceLocation texture;
    private final int texWidth;
    private final int texHeight;
    private final int u;
    private final int v;

    public TranslateImageButton(int x, int y, int w, int h,
                                int u, int v, int texWidth, int texHeight,
                                ResourceLocation texture,
                                OnPress press) {

        super(x, y, w, h, Component.empty(), press, DEFAULT_NARRATION);
        this.texture = texture;
        this.u = u;
        this.v = v;
        this.texWidth = texWidth;
        this.texHeight = texHeight;
    }

    @SuppressWarnings("null")
    @Override
    public void renderWidget(GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
        gui.blit(RenderType::guiTextured,texture, this.getX(), this.getY(), u, v, this.width, this.height, texWidth, texHeight);
    }
}

