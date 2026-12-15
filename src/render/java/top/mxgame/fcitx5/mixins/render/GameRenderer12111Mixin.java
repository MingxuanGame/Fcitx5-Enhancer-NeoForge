package top.mxgame.fcitx5.mixins.render;

import top.mxgame.fcitx5.render.RenderOverlayHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

@Mixin(GameRenderer.class)
public class GameRenderer12111Mixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphics;IIF)V"))
    private void wrapRender(Screen screen, GuiGraphics context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        original.call(screen, context, mouseX, mouseY, deltaTicks);
        RenderOverlayHelper.renderWaylandPreedit(context, minecraft.font);
        Renderable drawable = RenderOverlayHelper.resolveSelectedElement(context, minecraft.font, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GuiRenderState state = new GuiRenderState();
        GuiGraphics vContext = new GuiGraphics(minecraft, state, mouseX, mouseY);
        drawable.render(vContext, mouseX, mouseY, deltaTicks);

        List<ScreenRectangle> rectList = new ArrayList<>();
        state.forEachElement(simpleElementState -> rectList.add(simpleElementState.bounds()), GuiRenderState.TraverseRange.ALL);

        if (rectList.isEmpty()) {
            state.forEachText(textGuiElementRenderState -> rectList.add(textGuiElementRenderState.bounds()));
        }

        RenderOverlayHelper.drawRectangles(context, rectList);
    }
}
