package top.mxgame.fcitx5.mixins.render;

import top.mxgame.fcitx5.GlobalState;
import top.mxgame.fcitx5.render.RenderOverlayHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.FastColor;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public class GameRenderer1211Mixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphics;IIF)V"))
    private void wrapRender(Screen screen, GuiGraphics context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        GlobalState.simulateDrawing = false;
        original.call(screen, context, mouseX, mouseY, deltaTicks);
        RenderOverlayHelper.renderWaylandPreedit(context, minecraft.font);
        Renderable drawable = RenderOverlayHelper.resolveSelectedElement(context, minecraft.font, mouseX, mouseY);
        if (drawable == null) {
            return;
        }

        GlobalState.simulateDrawing = true;
        GuiGraphics vContext = new GuiGraphics(minecraft, MultiBufferSource.immediate(new ByteBufferBuilder(786432)));
        drawable.render(vContext, mouseX, mouseY, deltaTicks);
        GlobalState.simulateDrawing = false;

        RenderOverlayHelper.drawSimulatedRects(context, FastColor.ARGB32.color(50, 0, 0, 255));
    }
}
