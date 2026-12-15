package top.mxgame.fcitx5.screen;

import top.mxgame.fcitx5.Main;
import net.minecraft.ChatFormatting;
//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//? } else {
/*import net.minecraft.client.gui.GuiGraphics;
*///? }
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;
import org.jetbrains.annotations.NotNull;

public class IncompatibleNoticeScreen extends Screen {
    private final Screen parentScreen;

    public IncompatibleNoticeScreen(Screen parent) {
        super(Component.translatable("fcitx5.screen.incompatibleNotice.title"));
        this.parentScreen = parent;
    }

    @Override
    protected void init() {
        addRenderableWidget(Button.builder(Component.translatable("gui.back"), button -> onClose())
                .pos(width / 2 - 75, height / 2 + 25).build());
    }

    //? if >=26.1 {
    @Override
    public void extractRenderState(@NotNull GuiGraphicsExtractor context, int mouseX, int mouseY, float a) {
        super.extractRenderState(context, mouseX, mouseY, a);

        int centerX = width / 2;
        int centerY = height / 2;
        context.centeredText(font, Component.translatable("fcitx5.screen.incompatibleNotice.title")
                .withStyle(ChatFormatting.BOLD), centerX, centerY - 20, CommonColors.WHITE);
        context.centeredText(font, Component.translatable("fcitx5.screen.incompatibleNotice.content"), centerX, centerY, CommonColors.WHITE);
    }
    //? } else {
    /*@Override
    public void render(@NotNull GuiGraphics context, int mouseX, int mouseY, float a) {
        //? if <=1.20.1 {
        /^this.renderBackground(context);
        ^///? }
        super.render(context, mouseX, mouseY, a);

        int centerX = width / 2;
        int centerY = height / 2;
        context.drawCenteredString(font, Component.translatable("fcitx5.screen.incompatibleNotice.title")
                .withStyle(ChatFormatting.BOLD), centerX, centerY - 20, CommonColors.WHITE);
        context.drawCenteredString(font, Component.translatable("fcitx5.screen.incompatibleNotice.content"), centerX, centerY, CommonColors.WHITE);
    }
    *///? }

    @Override
    public void onClose() {
        Main.setScreen(parentScreen);
    }
}
