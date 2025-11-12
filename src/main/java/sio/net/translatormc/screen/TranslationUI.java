package sio.net.translatormc.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Arrays;
import java.util.List;

public class TranslationUI extends Screen {

    private EditBox inputField;
    private Button languageButton;
    private Button copyButton;
    private Button translateButton;
    private Button closeButton;

    private String selectedLanguage = "日本語";
    private final List<String> languages = Arrays.asList("日本語", "英語", "フランス語", "ドイツ語");
    private String translatedText = "";

    private final int panelWidth = 176 + 30; // 横を少し広く
    private final int panelHeight = 166;     // 縦はバニラ相当
    private int panelX;
    private int panelY;

    public TranslationUI() {
        super(Component.literal("翻訳ツール"));
    }

    @SuppressWarnings("null")
    @Override
    protected void init() {
        panelX = (this.width - panelWidth) / 2;
        panelY = (this.height - panelHeight) / 2;

        int padding = 12;

        int inputWidth = panelWidth - padding * 2;
        inputField = new EditBox(this.font, panelX + padding, panelY + 12, inputWidth, 20, Component.literal("入力"));
        this.addRenderableWidget(inputField);

        languageButton = Button.builder(Component.literal(selectedLanguage), button -> {
            int idx = (languages.indexOf(selectedLanguage) + 1) % languages.size();
            selectedLanguage = languages.get(idx);
            button.setMessage(Component.literal(selectedLanguage));
        }).bounds(panelX + padding, panelY + 12 + 24, 80, 20).build();
        this.addRenderableWidget(languageButton);

        translateButton = Button.builder(Component.literal("翻訳"), b -> {
            translatedText = "[" + selectedLanguage + "] " + inputField.getValue();
        }).bounds(panelX + padding + 100, panelY + 12 + 24, 80, 20).build();
        this.addRenderableWidget(translateButton);

        copyButton = Button.builder(Component.literal("コピー"), b -> {
            minecraft.keyboardHandler.setClipboard(translatedText);
        }).bounds(panelX + padding, panelY + panelHeight - 36, 80, 20).build();
        this.addRenderableWidget(copyButton);

        closeButton = Button.builder(Component.literal("×"), b -> Minecraft.getInstance().setScreen(null))
                .bounds(this.width - 25, 5, 20, 20).build();
        this.addRenderableWidget(closeButton);
    }

    // @Override
    // public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
    //     this.renderBackground(graphics, mouseX, mouseY, delta);

    //     int borderColor = 0xFF333333;
    //     int bgColor = 0xFF0F0F0F;
    //     graphics.fill(panelX - 4, panelY - 4, panelX + panelWidth + 4, panelY + panelHeight + 4, borderColor);
    //     graphics.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, bgColor);

    //     int boxX = panelX + 12;
    //     int boxY = panelY + 12 + 24 + 8;
    //     int boxW = panelWidth - 24;
    //     int boxH = panelHeight - (boxY - panelY) - 48;

    //     graphics.fill(boxX - 2, boxY - 2, boxX + boxW + 2, boxY + boxH + 2, 0xFF222222);
    //     graphics.fill(boxX, boxY, boxX + boxW, boxY + boxH, 0xFF000000);

    //     var wrapped = this.font.split(Component.literal(translatedText == null ? "" : translatedText), boxW - 8);
    //     int textY = boxY + 6;
    //     int lineHeight = this.font.lineHeight + 2;
    //     for (var line : wrapped) {
    //         if (textY > boxY + boxH - 6) break;
    //         graphics.drawString(this.font, line, boxX + 4, textY, 0xDDDDDD, false);
    //         textY += lineHeight;
    //     }

    //     super.render(graphics, mouseX, mouseY, delta);
    //     graphics.drawString(this.font, translatedText, this.width / 2 - 90, 160, 0xAAAAAA);
    //     graphics.drawCenteredString(this.font, "翻訳ツール", panelX + panelWidth / 2, panelY + 4, 0xFFFFFF);
    // }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

