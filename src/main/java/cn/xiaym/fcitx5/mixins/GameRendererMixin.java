//? if <26.3 {
/*package cn.xiaym.fcitx5.mixins;

import cn.xiaym.fcitx5.GlobalState;
import cn.xiaym.fcitx5.Main;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.minecraft.util.CommonColors;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Stack;

@Mixin(
        //? if >=26.2 {
        Gui.class
        //? } else {
        /^GameRenderer.class
        ^///? }
)
public class GameRendererMixin {
    //? if >=26.2 {
    @WrapOperation(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;extractScreen(Lnet/minecraft/client/gui/screens/Screen;Ljava/util/Stack;Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"))
    private static void wrapRender(Screen screen, Stack<Screen> backgroundLayers, GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        original.call(screen, backgroundLayers, context, mouseX, mouseY, deltaTicks);
        renderSelectionOverlay(context, mouseX, mouseY, deltaTicks);
    }
    //? } else {
    /^@WrapOperation(method = "extractGui", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"))
    private static void wrapRender(Screen screen, GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        original.call(screen, context, mouseX, mouseY, deltaTicks);
        renderSelectionOverlay(context, mouseX, mouseY, deltaTicks);
    }
    ^///? }

    @Unique
    private static void renderSelectionOverlay(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        Font textRenderer = minecraft.font;

        Optional<GuiEventListener> elementOpt = screen.getChildAt(mouseX, mouseY);
        GuiEventListener element;
        if (elementOpt.isEmpty() || !((GlobalState.selectedElement = element = elementOpt.get()) instanceof Renderable drawable)) {
            GlobalState.selectedElement = null;
            context.text(textRenderer, Component.translatable("fcitx5.selector.none"), 10, 10, CommonColors.WHITE, true);
            return;
        }

        context.text(textRenderer, Component.translatable("fcitx5.selector.selecting", element.getClass()
                .getSimpleName()), 10, 10, CommonColors.WHITE, true);

        GuiRenderState state = new GuiRenderState();
        GuiGraphicsExtractor vContext = new GuiGraphicsExtractor(minecraft, state, mouseX, mouseY);
        drawable.extractRenderState(vContext, mouseX, mouseY, deltaTicks);

        // Collect Elements
        List<ScreenRectangle> rectList = new ArrayList<>();
        state.forEachElement((simpleElementState) -> rectList.add(simpleElementState.bounds()), GuiRenderState.TraverseRange.ALL);

        // Typically PressableTextElement
        if (rectList.isEmpty()) {
            state.forEachText(textGuiElementRenderState -> rectList.add(textGuiElementRenderState.bounds()));
        }

        for (ScreenRectangle bounds : rectList) {
            if (bounds == null) {
                continue;
            }

            context.fill(bounds.left(), bounds.top(), bounds.right(), bounds.bottom(), ARGB.color(50, 0, 0, 255));
        }
    }
}
*///? }
