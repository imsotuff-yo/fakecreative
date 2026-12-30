package fakecreative;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.network.chat.Component;

public final class FakeCreative {
    private static boolean enabled;

    private FakeCreative() {}

    /** True only while faking. Real creative and spectator are never touched. */
    public static boolean active() {
        Minecraft mc = Minecraft.getInstance();
        return enabled && mc.player != null && mc.gameMode != null
            && mc.gameMode.getPlayerMode().isSurvival();
    }

    public static void set(boolean on) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.gameMode == null) return;
        if (on && !mc.gameMode.getPlayerMode().isSurvival()) return;
        enabled = on;
        mc.player.displayClientMessage(Component.literal(on ? "Fake creative: on" : "Fake creative: off"), false);
    }

    public static void toggle() {
        set(!enabled);
    }

    public static void reset() {
        enabled = false;
    }

    public static CreativeModeInventoryScreen menu() {
        Minecraft mc = Minecraft.getInstance();
        return new CreativeModeInventoryScreen(mc.player, mc.player.connection.enabledFeatures(),
            mc.options.operatorItemsTab().get());
    }
}
