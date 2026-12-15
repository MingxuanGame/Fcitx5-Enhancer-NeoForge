//? if <=1.21.5 {
/*package top.mxgame.fcitx5.mixins;

import top.mxgame.fcitx5.GlobalState;
import top.mxgame.fcitx5.compat.legacy.Rect;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.function.Function;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GuiGraphics.class)
public class GuiGraphicsMixin {
    @Inject(method = "flush", at = @At("HEAD"), cancellable = true)
    public void onDraw(CallbackInfo ci) {
        if (GlobalState.simulateDrawing) {
            ci.cancel();
        }
    }

    @Inject(method = "fill(Lnet/minecraft/client/renderer/RenderType;IIIIII)V", at = @At("HEAD"), cancellable = true)
    public void onFill(RenderType layer, int x1, int y1, int x2, int y2, int z, int color, CallbackInfo ci) {
        if (GlobalState.simulateDrawing) {
            if (x1 < x2) {
                int i = x1;
                x1 = x2;
                x2 = i;
            }

            if (y1 < y2) {
                int i = y1;
                y1 = y2;
                y2 = i;
            }

            GlobalState.simulatedRectSet.add(new Rect(x1, y1, x2, y2));
            ci.cancel();
        }
    }

    @Inject(method = "fillGradient(Lcom/mojang/blaze3d/vertex/VertexConsumer;IIIIIII)V", at = @At("HEAD"), cancellable = true)
    public void onFillGradient(VertexConsumer vertexConsumer, int startX, int startY, int endX, int endY, int z, int colorStart, int colorEnd, CallbackInfo ci) {
        if (GlobalState.simulateDrawing) {
            GlobalState.simulatedRectSet.add(new Rect(startX, startY, endX, endY));
            ci.cancel();
        }
    }

    //? if >=1.21.3 {
    @Inject(method = "innerBlit(Ljava/util/function/Function;Lnet/minecraft/resources/ResourceLocation;IIIIFFFFI)V", at = @At("HEAD"), cancellable = true)
    public void onDrawTexturedQuad_12104(Function<ResourceLocation, RenderType> renderLayers, ResourceLocation sprite, int x1, int x2, int y1, int y2, float u1, float u2, float v1, float v2, int color, CallbackInfo ci) {
        if (GlobalState.simulateDrawing) {
            GlobalState.simulatedRectSet.add(new Rect(x1, y1, x2, y2));
            ci.cancel();
        }
    }
    //? } else {
    /^@Inject(method = "innerBlit(Lnet/minecraft/resources/ResourceLocation;IIIIIFFFF)V", at = @At("HEAD"), cancellable = true)
    public void onDrawTexturedQuad1(ResourceLocation texture, int x1, int x2, int y1, int y2, int z, float u1, float u2, float v1, float v2, CallbackInfo ci) {
        if (GlobalState.simulateDrawing) {
            GlobalState.simulatedRectSet.add(new Rect(x1, y1, x2, y2));
            ci.cancel();
        }
    }

    @Inject(method = "innerBlit(Lnet/minecraft/resources/ResourceLocation;IIIIIFFFFFFFF)V", at = @At("HEAD"), cancellable = true)
    public void onDrawTexturedQuad2(ResourceLocation texture, int x1, int x2, int y1, int y2, int z, float u1, float u2, float v1, float v2, float red, float green, float blue, float alpha, CallbackInfo ci) {
        if (GlobalState.simulateDrawing) {
            GlobalState.simulatedRectSet.add(new Rect(x1, y1, x2, y2));
            ci.cancel();
        }
    }
    ^///? }

    @Inject(method = "drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;IIIZ)I", at = @At("HEAD"), cancellable = true)
    public void onDrawText1(Font textRenderer, FormattedCharSequence text, int x, int y, int color, boolean shadow, CallbackInfoReturnable<Integer> cir) {
        if (GlobalState.simulateDrawing) {
            int width = textRenderer.width(text);
            GlobalState.simulatedRectSet.add(new Rect(x, y, x + width, y + 9));
            cir.setReturnValue(0);
        }
    }

    @Inject(method = "drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)I", at = @At("HEAD"), cancellable = true)
    public void onDrawText2(Font textRenderer, String text, int x, int y, int color, boolean shadow, CallbackInfoReturnable<Integer> cir) {
        if (GlobalState.simulateDrawing) {
            int width = textRenderer.width(text);
            GlobalState.simulatedRectSet.add(new Rect(x, y, x + width, y + 9));
            cir.setReturnValue(0);
        }
    }
}
*///? }
