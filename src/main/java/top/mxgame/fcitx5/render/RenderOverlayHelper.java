package top.mxgame.fcitx5.render;

import top.mxgame.fcitx5.GlobalState;
import top.mxgame.fcitx5.Main;
//? if <=1.21.11 {
/*import top.mxgame.fcitx5.config.ModConfig;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;
import java.util.Optional;
*///? }
//? if >=26.1 {
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.minecraft.util.CommonColors;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
//? }
//? if <=1.21.5 {
/*import top.mxgame.fcitx5.compat.legacy.Rect;
import java.util.Iterator;
*///? }
//? if >=1.21.8 && <=1.21.11 {
/*import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.util.ARGB;
import java.util.List;
*///? }

public class RenderOverlayHelper {
    //? if >=26.1 {
    public static void renderSelectionOverlay(Minecraft minecraft, GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return;
        }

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
    //? }

    //? if <=1.21.11 {
    /*public static void renderWaylandPreedit(GuiGraphics context, Font textRenderer) {
        if (GlobalState.waylandPreedit == null || !ModConfig.nativeWaylandOverlayEnabled) {
            return;
        }

        int width = textRenderer.width(GlobalState.waylandPreedit);
        int x = ModConfig.nativeWaylandOverlayX, y = ModConfig.nativeWaylandOverlayY, padding = 3;

        context.fill(x - padding, y - padding, x + width + padding, y + 10 + padding, CommonColors.WHITE);
        context.drawString(textRenderer, GlobalState.waylandPreedit, x, y, CommonColors.BLACK, false);
    }

    public static Renderable resolveSelectedElement(GuiGraphics context, Font textRenderer, int mouseX, int mouseY) {
        Screen screen = Main.getScreen();
        if (!GlobalState.selectingElement || screen == null) {
            return null;
        }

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
    *///? }

    //? if >=1.21.8 && <=1.21.11 {
    /*public static void drawRectangles(GuiGraphics context, List<ScreenRectangle> rectList) {
        for (ScreenRectangle bounds : rectList) {
            if (bounds == null) {
                continue;
            }

            context.fill(bounds.left(), bounds.top(), bounds.right(), bounds.bottom(), ARGB.color(50, 0, 0, 255));
        }
    }
    *///? }

    //? if <=1.21.5 {
    /*public static void drawSimulatedRects(GuiGraphics context, int color) {
        Iterator<Rect> it = GlobalState.simulatedRectSet.iterator();
        while (it.hasNext()) {
            Rect rect = it.next();
            context.fill(rect.x1(), rect.y1(), rect.x2(), rect.y2(), color);
            it.remove();
        }
    }
    *///? }
}
