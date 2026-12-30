package fakecreative.mixin;

import fakecreative.FakeCreative;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeScreenMixin {
    // Look, don't touch: no taking, moving or dropping items
    @Inject(method = "slotClicked", at = @At("HEAD"), cancellable = true)
    private void fakecreative$noTaking(Slot slot, int slotId, int button, ClickType type, CallbackInfo ci) {
        if (FakeCreative.active()) ci.cancel();
    }
}
