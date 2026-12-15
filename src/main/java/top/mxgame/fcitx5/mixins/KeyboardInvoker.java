//? if <=1.21.11 {
/*package top.mxgame.fcitx5.mixins;

import net.minecraft.client.KeyboardHandler;
//? if >=1.21.10 {
import net.minecraft.client.input.CharacterEvent;
//? }
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(KeyboardHandler.class)
public interface KeyboardInvoker {
    @Invoker("charTyped")
    void invokeCharTyped(long window,
                         //? if >=1.21.10 {
                         CharacterEvent event
                         //? } else {
                         /^int codePoint, int modifiers
                         ^///? }
    );
}
*///? }
