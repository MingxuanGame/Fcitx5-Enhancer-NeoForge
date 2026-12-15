package top.mxgame.fcitx5.mixins;

import top.mxgame.fcitx5.GlobalState;
import top.mxgame.fcitx5.IMBlockerListener;
import top.mxgame.fcitx5.Main;
import top.mxgame.fcitx5.config.ModConfig;
import top.mxgame.fcitx5.config.rules.ElementRule;
import top.mxgame.fcitx5.config.rules.ScreenRule;
import top.mxgame.fcitx5.screen.ElementRuleEditScreen;
import top.mxgame.fcitx5.screen.ScreenRuleEditScreen;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
//? if >=1.21.10 {
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
//? }
import net.minecraft.network.chat.Component;
//? if >=26.3 {
import org.lwjgl.sdl.SDLMouse;
//? } else {
/*import org.lwjgl.glfw.GLFW;
*///? }
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if <26.3 {
/*import java.nio.file.Path;
*///? }
import java.util.List;
import java.util.Optional;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {
    @Unique
    private static final long HANDLE = Minecraft.getInstance().getWindow()
            //? if >=1.21.10 {
            .handle();
            //? } else {
            /*.getWindow();
            *///? }

    //? if >=1.21.10 {
    @Inject(method = "onButton", at = @At("HEAD"), cancellable = true)
    public void onMouseButton(long window, MouseButtonInfo input, int action, CallbackInfo ci) {
        int button = input.button();
    //? } else {
    /*@Inject(method = "onPress", at = @At("HEAD"), cancellable = true)
    public void onMouseButton(long window, int button, int action, int modifiers, CallbackInfo ci) {
    *///? }
        Screen screen = Main.getScreen();
        if (window != HANDLE || screen == null || !GlobalState.selectingElement) {
            return;
        }

        ci.cancel();

        switch (button) {
            //? if >=26.3 {
            case SDLMouse.SDL_BUTTON_LEFT -> {
            //? } else {
            /*case GLFW.GLFW_MOUSE_BUTTON_LEFT -> {
            *///? }
                if (GlobalState.selectedElement == null) {
                    return;
                }

                ElementRule rule = ModConfig.getOrCreateElementRule(screen.getClass()
                        .getName(), GlobalState.selectedElement.getClass().getName());
                Main.showToast(Component.translatable("fcitx5.selector.completed"), Component.translatable(rule.comment() == null ? "fcitx5.selector.new" : "fcitx5.selector.existing"));

                Main.setScreen(new ElementRuleEditScreen(screen, rule, () -> ModConfig.userElementRules.remove(rule), newValue -> {
                    ModConfig.updateList(ModConfig.userElementRules, rule, newValue);
                    ModConfig.saveConfig();
                }));
            }

            //? if >=26.3 {
            case SDLMouse.SDL_BUTTON_RIGHT -> {
            //? } else {
            /*case GLFW.GLFW_MOUSE_BUTTON_RIGHT -> {
            *///? }
                ScreenRule rule = ModConfig.getOrCreateScreenRule(screen.getClass().getName());
                Main.showToast(Component.translatable("fcitx5.selector.completed"), Component.translatable(rule.comment() == null ? "fcitx5.selector.new" : "fcitx5.selector.existing"));

                Main.setScreen(new ScreenRuleEditScreen(screen, rule, () -> ModConfig.userScreenRules.remove(rule), newValue -> {
                    ModConfig.updateList(ModConfig.userScreenRules, rule, newValue);
                    ModConfig.saveConfig();
                }));
            }

            default -> {
                return;
            }
        }

        GlobalState.selectingElement = false;
    }

    //? if >=1.21.10 {
    @WrapOperation(method = "onButton", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z"))
    public boolean onMouseClickedElement(Screen instance, MouseButtonEvent click, boolean b, Operation<Boolean> original) {
        boolean originalResult = original.call(instance, click, b);
        notifyElementFocus(instance, click.x(), click.y());
        return originalResult;
    }
    //? } else if >=1.21.3 {
    /*@WrapOperation(method = "onPress", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(DDI)Z"))
    public boolean onMouseClickedElement(Screen instance, double d, double e, int i, Operation<Boolean> original) {
        boolean originalResult = original.call(instance, d, e, i);
        notifyElementFocus(instance, d, e);
        return originalResult;
    }
    *///? } else if >=1.20.2 {
    /*@WrapOperation(method = "lambda$onPress$0([ZLnet/minecraft/client/gui/screens/Screen;DDI)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(DDI)Z"))
    private static boolean onMouseClickedElement(Screen instance, double d, double e, int i, Operation<Boolean> original) {
        boolean originalResult = original.call(instance, d, e, i);
        notifyElementFocus(instance, d, e);
        return originalResult;
    }
    *///? } else {
    /*@WrapOperation(method = "lambda$onPress$0([ZLnet/minecraft/client/gui/screens/Screen;DDI)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(DDI)Z"))
    private boolean onMouseClickedElement(Screen instance, double d, double e, int i, Operation<Boolean> original) {
        boolean originalResult = original.call(instance, d, e, i);
        notifyElementFocus(instance, d, e);
        return originalResult;
    }
    *///? }

    @Unique
    private static void notifyElementFocus(Screen instance, double x, double y) {
        Screen screen = Main.getScreen();
        if (screen == null) {
            return;
        }

        Optional<GuiEventListener> hoveredOpt = instance.getChildAt(x, y);
        IMBlockerListener.onElementFocus(hoveredOpt.orElse(null), screen);
    }

    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    public void onMouseScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
        if (window == HANDLE && GlobalState.selectingElement) {
            ci.cancel();
        }
    }

    @Inject(method = "onDrop", at = @At("HEAD"), cancellable = true)
    //? if >=26.3 {
    public void onFilesDropped(long window, List<String> rawPaths, CallbackInfo ci) {
        if (GlobalState.selectingElement) {
            ci.cancel();
        }
    }
    //? } else if >=1.21.1 {
    /*public void onFilesDropped(long window, List<Path> paths, int invalidFilesCount, CallbackInfo ci) {
        if (window == HANDLE && GlobalState.selectingElement) {
            ci.cancel();
        }
    }
    *///? } else {
    /*public void onFilesDropped(long window, List<Path> paths, CallbackInfo ci) {
        if (window == HANDLE && GlobalState.selectingElement) {
            ci.cancel();
        }
    }
    *///? }
}
