package top.mxgame.fcitx5;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/**
 * This MixinConfigPlugin intercepts mixins' loading on non-Linux platforms.
 */
public class MixinPlugin implements IMixinConfigPlugin {
    /**
     * Indicates if the operating system is Linux.
     * <p>
     * Evaluated here so Mixin preparation never loads {@link Main} or Minecraft classes early.
     */
    public static final boolean IS_LINUX = System.getProperty("os.name").toLowerCase().contains("linux");

    @Override
    public boolean shouldApplyMixin(String s, String s1) {
        return IS_LINUX;
    }

    @Override
    public void onLoad(String s) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public void acceptTargets(Set<String> set, Set<String> set1) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String s, ClassNode classNode, String s1, IMixinInfo iMixinInfo) {
    }

    @Override
    public void postApply(String s, ClassNode classNode, String s1, IMixinInfo iMixinInfo) {
    }
}
