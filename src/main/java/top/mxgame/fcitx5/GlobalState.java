package top.mxgame.fcitx5;

import top.mxgame.fcitx5.mixins.EditBoxMixin;
import top.mxgame.fcitx5.mixins.KeyboardHandlerMixin;
import net.minecraft.client.gui.components.events.GuiEventListener;
//? if <=1.21.5 {
/*import top.mxgame.fcitx5.compat.legacy.Rect;
import java.util.HashSet;
import java.util.Set;
*///? }

public class GlobalState {
    public static boolean gameInitialized = false;

    /**
     * Indicates if a new screen is opening, used to intercept the user's input event.
     *
     * @see EditBoxMixin
     */
    public static boolean newScrOpening = false;

    /**
     * Decides if the user can pass input events to the game. <br>
     * Used to intercept duplicated input events. <br>
     * <br/>
     * The internal logic is: <br>
     * * First, the user opens the chat screen, here becomes false; <br>
     * * Then, the user clicked on their keyboard, here becomes true.
     *
     * @see KeyboardHandlerMixin
     * @see EditBoxMixin
     */
    public static boolean allowToType = false;

    public static boolean selectingElement = false;
    public static GuiEventListener selectedElement = null;

    //? if <=1.21.11 {
    /*public static String waylandPreedit = null;
    *///? }

    //? if <=1.21.5 {
    /*public static boolean simulateDrawing = false;
    public static Set<Rect> simulatedRectSet = new HashSet<>();
    *///? }
}
