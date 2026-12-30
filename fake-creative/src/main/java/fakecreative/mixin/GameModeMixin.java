package fakecreative.mixin;

import fakecreative.FakeCreative;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public class GameModeMixin {
    // Hides hearts, hunger, armor and air
    @Inject(method = "canHurtPlayer", at = @At("HEAD"), cancellable = true)
    private void fakecreative$hideHealth(CallbackInfoReturnable<Boolean> cir) {
        if (FakeCreative.active()) cir.setReturnValue(false);
    }

    // Hides the XP bar
    @Inject(method = "hasExperience", at = @At("HEAD"), cancellable = true)
    private void fakecreative$hideXp(CallbackInfoReturnable<Boolean> cir) {
        if (FakeCreative.active()) cir.setReturnValue(false);
    }
}
