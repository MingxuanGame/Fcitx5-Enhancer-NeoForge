package top.mxgame.fcitx5;

import top.mxgame.fcitx5.config.ModConfig;
import top.mxgame.fcitx5.screen.IncompatibleNoticeScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
//? if >=1.20.2 {
import net.neoforged.api.distmarker.Dist;
//? } else {
/*import net.minecraftforge.api.distmarker.Dist;
*///? }
//? if >=1.20.6 {
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
//? } else if >=1.20.2 {
/*import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.ConfigScreenHandler;
*///? } else {
/*import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
*///? }

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Client entry point of the mod. <br>
 *
 * @see Fcitx5
 */
//? if >=1.20.6 {
@Mod(value = Main.MOD_ID, dist = Dist.CLIENT)
//? } else {
/*@Mod(Main.MOD_ID)
*///? }
public class Main {
    public static final String MOD_ID = "fcitx5_enhancer";
    /**
     * Indicates if the operating system is Linux.
     * <br><br>
     * Fcitx5-Enhancer is **not** able to run on OSs other than Linux, and it will cause crashes initially.
     * We use this constant to avoid crashes and make it safe for mod-pack developers.
     */
    public static final boolean IS_LINUX = System.getProperty("os.name").toLowerCase().contains("linux");

    //? if <=1.20.4 {
    /*public Main() {
        if (FMLEnvironment.dist != Dist.CLIENT) {
            return;
        }

        registerLegacyConfigScreen();
        initializeClient();
    }

    private static void registerLegacyConfigScreen() {
        ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> createConfigScreen(parent)));
    }
    *///? } else {
    public Main(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class,
                (modContainer, parent) -> createConfigScreen(parent));

        initializeClient();
    }
    //? }

    private static Screen createConfigScreen(Screen parent) {
        return IS_LINUX ? ModConfig.createScreen(parent) : new IncompatibleNoticeScreen(parent);
    }

    private static void initializeClient() {
        if (!IS_LINUX) {
            Fcitx5.LOGGER.warn("Warning - You're trying loading Fcitx5-Enhancer on non-Linux platform, which is unsupported! - Disabling.");
            return;
        }

        Throwable throwable = tryLoadLibrary("libfcitx5_detector.so");
        if (throwable != null) {
            Fcitx5.LOGGER.error("Failed to load native library for Fcitx5-Enhancer!");
            Fcitx5.LOGGER.error("Please refer to the README at GitHub for more information:");
            Fcitx5.LOGGER.error(" -> https://github.com/MingxuanGame/Fcitx5-Enhancer-NeoForge");

            throw new RuntimeException(throwable);
        }

        Fcitx5.initialize();
        if (!Fcitx5.findWindow()) {
            Fcitx5.LOGGER.warn("Fcitx5 is not running, this mod will not take effect unless it's started.");
        }
    }

    public static Throwable tryLoadLibrary(String name) {
        Path dataDir = FMLPaths.GAMEDIR.get().resolve(".fcitx5-enhancer");
        if (Files.notExists(dataDir)) {
            try {
                Files.createDirectory(dataDir);
            } catch (IOException ex) {
                Fcitx5.LOGGER.error("Failed to create data directory!");
                throw new RuntimeException(ex);
            }
        }

        Path nativeLib = dataDir.resolve(name);
        try {
            if (Files.exists(nativeLib)) {
                Fcitx5.LOGGER.info("Found custom library {}, loading...", name);
            } else {
                Fcitx5.LOGGER.info("Extracting and loading built-in library {}...", name);
                nativeLib = dataDir.resolve("internal_" + name);
                try (InputStream in = Main.class.getResourceAsStream("/native/" + name)) {
                    if (in == null) {
                        Fcitx5.LOGGER.error("Can't find built-in native library {} in Fcitx5-Enhancer's JAR!", name);
                        Fcitx5.LOGGER.error("And we can't find your custom native library, the game WILL CRASH.");
                        throw new IllegalStateException();
                    }

                    Files.copy(in, nativeLib, StandardCopyOption.REPLACE_EXISTING);
                }
            }

            System.load(nativeLib.toAbsolutePath().toString());
            return null;
        } catch (Throwable ex) {
            return ex;
        }
    }

    public static void setScreen(Screen screen) {
        //? if >=26.2 {
        Minecraft.getInstance().setScreenAndShow(screen);
        //? } else {
        /*Minecraft.getInstance().setScreen(screen);
        *///? }
    }

    public static Screen getScreen() {
        //? if >=26.2 {
        return Minecraft.getInstance().gui.screen();
        //? } else {
        /*return Minecraft.getInstance().screen;
        *///? }
    }

    public static void showToast(Component title, Component description) {
        //? if >=26.2 {
        SystemToast.add(Minecraft.getInstance().gui.toastManager(), new SystemToast.SystemToastId(3000), title, description);
        //? } else if >=1.21.3 {
        /*SystemToast.add(Minecraft.getInstance().getToastManager(), new SystemToast.SystemToastId(3000), title, description);
        *///? } else if >=1.20.4 {
        /*SystemToast.add(Minecraft.getInstance().getToasts(), new SystemToast.SystemToastId(3000), title, description);
        *///? } else {
        /*SystemToast.add(Minecraft.getInstance().getToasts(), SystemToast.SystemToastIds.PERIODIC_NOTIFICATION, title, description);
        *///? }
    }
}
