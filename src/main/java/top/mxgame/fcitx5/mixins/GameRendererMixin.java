//? if <=26.1.2 {
/*package top.mxgame.fcitx5.mixins;

import top.mxgame.fcitx5.GlobalState;
import top.mxgame.fcitx5.Main;
import top.mxgame.fcitx5.config.ModConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;
//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.util.ARGB;
//? } else if >=1.21.8 {
/^import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.ARGB;
^///? } else if >=1.21.3 {
/^import top.mxgame.fcitx5.compat.legacy.Rect;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import java.util.Iterator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.ARGB;
^///? } else if >=1.21.1 {
/^import top.mxgame.fcitx5.compat.legacy.Rect;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import java.util.Iterator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.FastColor;
^///? } else {
/^import top.mxgame.fcitx5.compat.legacy.Rect;
import com.mojang.blaze3d.vertex.BufferBuilder;
import java.util.Iterator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.FastColor;
^///? }
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    //? if >=26.1 {
    @WrapOperation(method = "extractGui", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"))
    private void wrapRender(Screen screen, GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        original.call(screen, context, mouseX, mouseY, deltaTicks);
        renderOverlays(context, mouseX, mouseY, deltaTicks);
    }
    //? } else if >=1.21.8 {
    /^@WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphics;IIF)V"))
    private void wrapRender(Screen screen, GuiGraphics context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        original.call(screen, context, mouseX, mouseY, deltaTicks);
        renderOverlays(context, mouseX, mouseY, deltaTicks);
    }
    ^///? } else if >=1.20.2 {
    /^@WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphics;IIF)V"))
    private void wrapRender(Screen screen, GuiGraphics context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        GlobalState.simulateDrawing = false;
        original.call(screen, context, mouseX, mouseY, deltaTicks);
        renderOverlays(context, mouseX, mouseY, deltaTicks);
    }
    ^///? } else {
    /^@WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/client/ForgeHooksClient;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphics;IIF)V"))
    private void wrapRender(Screen screen, GuiGraphics context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        GlobalState.simulateDrawing = false;
        original.call(screen, context, mouseX, mouseY, deltaTicks);
        renderOverlays(context, mouseX, mouseY, deltaTicks);
    }
    ^///? }

    //? if >=26.1 {
    @Unique
    private void renderOverlays(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks) {
        renderSelectionOverlay(context, mouseX, mouseY, deltaTicks);
    }
    //? } else {
    /^@Unique
    private void renderOverlays(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
        renderWaylandPreedit(context);
        renderSelectionOverlay(context, mouseX, mouseY, deltaTicks);
    }

    @Unique
    private void renderWaylandPreedit(GuiGraphics context) {
        if (GlobalState.waylandPreedit == null || !ModConfig.nativeWaylandOverlayEnabled) {
            return;
        }

        Font textRenderer = minecraft.font;
        int width = textRenderer.width(GlobalState.waylandPreedit);
        int x = ModConfig.nativeWaylandOverlayX, y = ModConfig.nativeWaylandOverlayY, padding = 3;

        context.fill(x - padding, y - padding, x + width + padding, y + 10 + padding, CommonColors.WHITE);
        context.drawString(textRenderer, GlobalState.waylandPreedit, x, y, CommonColors.BLACK, false);
    }
    ^///? }

    //? if >=26.1 {
    @Unique
    private Renderable resolveSelectedElement(GuiGraphicsExtractor context, Font textRenderer, Screen screen, int mouseX, int mouseY) {
        Optional<GuiEventListener> elementOpt = screen.getChildAt(mouseX, mouseY);
        GuiEventListener element;
        if (elementOpt.isEmpty() || !((GlobalState.selectedElement = element = elementOpt.get()) instanceof Renderable drawable)) {
            GlobalState.selectedElement = null;
            context.text(textRenderer, Component.translatable("fcitx5.selector.none"), 10, 10, CommonColors.WHITE, true);
            return null;
        }

        context.text(textRenderer, Component.translatable("fcitx5.selector.selecting", element.getClass()
                .getSimpleName()), 10, 10, CommonColors.WHITE, true);
        return drawable;
    }

    @Unique
    private void renderSelectionOverlay(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

        Renderable drawable = resolveSelectedElement(context, minecraft.font, screen, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GuiRenderState state = new GuiRenderState();
        GuiGraphicsExtractor vContext = new GuiGraphicsExtractor(minecraft, state, mouseX, mouseY);
        drawable.extractRenderState(vContext, mouseX, mouseY, deltaTicks);

        List<ScreenRectangle> rectList = new ArrayList<>();
        state.forEachElement((simpleElementState) -> rectList.add(simpleElementState.bounds()), GuiRenderState.TraverseRange.ALL);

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
    //? } else {
    /^@Unique
    private Renderable resolveSelectedElement(GuiGraphics context, Font textRenderer, Screen screen, int mouseX, int mouseY) {
        Optional<GuiEventListener> elementOpt = screen.getChildAt(mouseX, mouseY);
        GuiEventListener element;
        if (elementOpt.isEmpty() || !((GlobalState.selectedElement = element = elementOpt.get()) instanceof Renderable drawable)) {
            GlobalState.selectedElement = null;
            context.drawString(textRenderer, Component.translatable("fcitx5.selector.none"), 10, 10, CommonColors.WHITE, true);
            return null;
        }

        context.drawString(textRenderer, Component.translatable("fcitx5.selector.selecting", element.getClass()
                .getSimpleName()), 10, 10, CommonColors.WHITE, true);
        return drawable;
    }
    ^///? }

    //? if 1.21.11 {
    /^@Unique
    private void renderSelectionOverlay(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

        Renderable drawable = resolveSelectedElement(context, minecraft.font, screen, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GuiRenderState state = new GuiRenderState();
        GuiGraphics vContext = new GuiGraphics(minecraft, state, mouseX, mouseY);
        drawable.render(vContext, mouseX, mouseY, deltaTicks);

        List<ScreenRectangle> rectList = new ArrayList<>();
        state.forEachElement((simpleElementState) -> rectList.add(simpleElementState.bounds()), GuiRenderState.TraverseRange.ALL);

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
    ^///? } else if 1.21.10 {
    /^@Unique
    private void renderSelectionOverlay(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

        Renderable drawable = resolveSelectedElement(context, minecraft.font, screen, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GuiRenderState state = new GuiRenderState();
        GuiGraphics vContext = new GuiGraphics(minecraft, state);
        drawable.render(vContext, mouseX, mouseY, deltaTicks);

        List<ScreenRectangle> rectList = new ArrayList<>();
        state.forEachElement((simpleElementState) -> rectList.add(simpleElementState.bounds()), GuiRenderState.TraverseRange.ALL);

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
    ^///? } else if 1.21.8 {
    /^@Unique
    private void renderSelectionOverlay(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

        Renderable drawable = resolveSelectedElement(context, minecraft.font, screen, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GuiRenderState state = new GuiRenderState();
        GuiGraphics vContext = new GuiGraphics(minecraft, state);
        drawable.render(vContext, mouseX, mouseY, deltaTicks);

        List<ScreenRectangle> rectList = new ArrayList<>();
        state.forEachElement((simpleElementState, depth) -> rectList.add(simpleElementState.bounds()), GuiRenderState.TraverseRange.ALL);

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
    ^///? } else if >=1.21.3 && <26.1 {
    /^@Unique
    private void renderSelectionOverlay(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

        Renderable drawable = resolveSelectedElement(context, minecraft.font, screen, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GlobalState.simulateDrawing = true;
        GuiGraphics vContext = new GuiGraphics(minecraft, MultiBufferSource.immediate(new ByteBufferBuilder(786432)));
        drawable.render(vContext, mouseX, mouseY, deltaTicks);
        GlobalState.simulateDrawing = false;

        Iterator<Rect> it = GlobalState.simulatedRectSet.iterator();
        while (it.hasNext()) {
            Rect rect = it.next();
            context.fill(rect.x1(), rect.y1(), rect.x2(), rect.y2(), ARGB.color(50, 0, 0, 255));
            it.remove();
        }
    }
    ^///? } else if >=1.21.1 && <1.21.3 {
    /^@Unique
    private void renderSelectionOverlay(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

        Renderable drawable = resolveSelectedElement(context, minecraft.font, screen, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GlobalState.simulateDrawing = true;
        GuiGraphics vContext = new GuiGraphics(minecraft, MultiBufferSource.immediate(new ByteBufferBuilder(786432)));
        drawable.render(vContext, mouseX, mouseY, deltaTicks);
        GlobalState.simulateDrawing = false;

        Iterator<Rect> it = GlobalState.simulatedRectSet.iterator();
        while (it.hasNext()) {
            Rect rect = it.next();
            context.fill(rect.x1(), rect.y1(), rect.x2(), rect.y2(), FastColor.ARGB32.color(50, 0, 0, 255));
            it.remove();
        }
    }
    ^///? } else if <1.21.1 {
    /^@Unique
    private void renderSelectionOverlay(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

        Renderable drawable = resolveSelectedElement(context, minecraft.font, screen, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GlobalState.simulateDrawing = true;
        GuiGraphics vContext = new GuiGraphics(minecraft, MultiBufferSource.immediate(new BufferBuilder(786432)));
        drawable.render(vContext, mouseX, mouseY, deltaTicks);
        GlobalState.simulateDrawing = false;

        Iterator<Rect> it = GlobalState.simulatedRectSet.iterator();
        while (it.hasNext()) {
            Rect rect = it.next();
            context.fill(rect.x1(), rect.y1(), rect.x2(), rect.y2(), FastColor.ARGB32.color(50, 0, 0, 255));
            it.remove();
        }
    }
    ^///? }
}
*///? }
