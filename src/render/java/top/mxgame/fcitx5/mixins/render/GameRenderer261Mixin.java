package top.mxgame.fcitx5.mixins.render;

import top.mxgame.fcitx5.render.RenderOverlayHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public class GameRenderer261Mixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @WrapOperation(method = "extractGui", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;drawScreen(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"))
    private void wrapRender(Screen screen, GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, Operation<Void> original) {
        original.call(screen, context, mouseX, mouseY, deltaTicks);
        RenderOverlayHelper.renderSelectionOverlay(minecraft, context, mouseX, mouseY, deltaTicks);
    }
}
