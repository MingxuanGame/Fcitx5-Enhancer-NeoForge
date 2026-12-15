package top.mxgame.fcitx5.mixins;

import top.mxgame.fcitx5.Fcitx5;
import top.mxgame.fcitx5.Fcitx5Wayland;
import top.mxgame.fcitx5.GlobalState;
import top.mxgame.fcitx5.IMBlockerListener;
import top.mxgame.fcitx5.Main;
import top.mxgame.fcitx5.config.ModConfig;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
//? if <=1.21.11 {
/*import net.minecraft.client.KeyboardHandler;
*///? }
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
//? if >=1.21.10 && <26.2 {
import net.minecraft.client.gui.components.ChatComponent;
//? }
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.main.GameConfig;
//? if <=1.21.11 {
/*
//? if >=1.21.10 {
import net.minecraft.client.input.CharacterEvent;
//? }
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWNativeWayland;
*///? }
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    //? if >=26.2 {
    @Shadow
    @Final
    public Gui gui;
    //? } else {
    /*@Shadow
    public Screen screen;
    *///? }

    @Shadow
    @Final
    private Window window;

    //? if <=1.21.11 {
    /*@Shadow
    @Final
    public KeyboardHandler keyboardHandler;

    @Unique
    private static boolean isWayland = false;
    *///? }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void onInit(GameConfig args, CallbackInfo ci) {
        //? if <=1.21.11 {
        /*if (GLFW.glfwGetPlatform() == GLFW.GLFW_PLATFORM_WAYLAND) {
            Fcitx5.LOGGER.info("Wayland detected - loading wayland support library...");
            Throwable throwable = Main.tryLoadLibrary("libwayland_support.so");
            if (throwable != null) {
                Fcitx5.LOGGER.warn("Can't load wayland support library, relevant functionalities will be disabled!", throwable);
            } else {
                Fcitx5Wayland.initialize(GLFWNativeWayland.glfwGetWaylandDisplay());
                Fcitx5Wayland.onCommitString = text -> {
                    long handle = window
                            //? if >=1.21.10 {
                            .handle();
                            //? } else {
                            /^.getWindow();
                            ^///? }
                    for (int i = 0, len = text.length(); i < len; ) {
                        int codePoint = Character.codePointAt(text, i);
                        ((KeyboardInvoker) keyboardHandler).invokeCharTyped(handle,
                                //? if >=1.21.10 {
                                new CharacterEvent(codePoint, 0)
                                //? } else {
                                /^codePoint, 0
                                ^///? }
                        );
                        i += Character.charCount(codePoint);
                    }
                };
                Fcitx5Wayland.onPreeditString = text -> GlobalState.waylandPreedit = text;

                isWayland = true;
                onResolutionChanged(null);
            }
        }
        *///? }
        GlobalState.gameInitialized = true;
    }

    //? if <=1.21.11 {
    /*@Inject(method = "resizeDisplay", at = @At("HEAD"))
    private void onResolutionChanged(CallbackInfo ci) {
        if (isWayland) {
            Fcitx5Wayland.updateWindow(window.getWidth(), window.getHeight() + 50);
        }
    }
    *///? }

    //? if <26.2 {
    /*@Inject(method = "setScreen", at = @At("HEAD"))
    private void setScreen(Screen screen, CallbackInfo ci) {
        Fcitx5.disarmEndKeyGrace();
        if (ModConfig.imBlockerEnabled) {
            IMBlockerListener.onScreenOpen(screen, this.screen);
        }

        boolean screenOpening = screen != null;
        GlobalState.newScrOpening = screenOpening;
        GlobalState.allowToType = !screenOpening;

        GlobalState.selectingElement = false;
    }

    //? if >=1.21.10 {
    @Inject(method = "openChatScreen", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;getChat()Lnet/minecraft/client/gui/components/ChatComponent;"))
    public void openChatScreen(ChatComponent.ChatMethod method, CallbackInfo ci) {
        String text = method.prefix();
    //? } else {
    /^@Inject(method = "openChatScreen", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;setScreen(Lnet/minecraft/client/gui/screens/Screen;)V", ordinal = 1))
    public void openChatScreen(String text, CallbackInfo ci) {
    ^///? }
        if (text == null || !text.startsWith("/")) {
            return;
        }

        if (ModConfig.imBlockerEnabled && ModConfig.builtinCommandSuppressDirect) {
            IMBlockerListener.suppress();
        }
    }
    *///? }

    @Inject(method = "tick", at = @At("TAIL"))
    public void onTickEnd(CallbackInfo ci) {
        if (!GlobalState.selectingElement) {
            if (ModConfig.selectElementKey.matchesCurrentKey() &&
                    //? if >=26.2 {
                    gui.screen() != null
                    //? } else {
                    /*screen != null
                    *///? }
            ) {
                GlobalState.selectingElement = true;
            }
        } else {
            //? if >=26.3 {
            if (InputConstants.isKeyDown(InputConstants.KEY_ESCAPE)) {
            //? } else if >=1.21.10 {
            /*if (InputConstants.isKeyDown(window, InputConstants.KEY_ESCAPE)) {
            *///? } else {
            /*if (InputConstants.isKeyDown(window.getWindow(), InputConstants.KEY_ESCAPE)) {
            *///? }
                GlobalState.selectingElement = false;
            }
        }
    }
}
