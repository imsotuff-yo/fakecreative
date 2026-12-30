package fakecreative.mixin;

import fakecreative.FakeCreative;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin {
    // Lets the creative menu stay open. Only true while that menu is on screen.
    @Inject(method = "hasInfiniteMaterials", at = @At("HEAD"), cancellable = true)
    private void fakecreative$menuOnly(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof LocalPlayer
                && Minecraft.getInstance().screen instanceof CreativeModeInventoryScreen
                && FakeCreative.active()) {
            cir.setReturnValue(true);
        }
    }
}
