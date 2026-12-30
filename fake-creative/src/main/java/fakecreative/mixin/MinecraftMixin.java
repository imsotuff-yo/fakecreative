package fakecreative.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import fakecreative.FakeCreative;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Unique
    private boolean fakecreative$comboDown;

    // F3 + F4 toggles fake creative
    @Inject(method = "tick", at = @At("TAIL"))
    private void fakecreative$tick(CallbackInfo ci) {
        Minecraft mc = (Minecraft) (Object) this;
        if (mc.player == null) {
            FakeCreative.reset();
            return;
        }
        boolean down = InputConstants.isKeyDown(mc.getWindow(), GLFW.GLFW_KEY_F3)
            && InputConstants.isKeyDown(mc.getWindow(), GLFW.GLFW_KEY_F4);
        if (down && !fakecreative$comboDown) FakeCreative.toggle();
        fakecreative$comboDown = down;
    }

    // Pressing E opens the creative menu instead of the normal inventory
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen fakecreative$swapInventory(Screen screen) {
        if (screen instanceof InventoryScreen && FakeCreative.active()) return FakeCreative.menu();
        return screen;
    }
}
