package fakecreative.mixin;

import fakecreative.FakeCreative;
import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ConnectionMixin {
    // These two commands stay on your computer and are not sent to the server
    @Inject(method = "sendCommand", at = @At("HEAD"), cancellable = true)
    private void fakecreative$command(String command, CallbackInfo ci) {
        if (command.equals("gamemode creative")) {
            FakeCreative.set(true);
            ci.cancel();
        } else if (command.equals("gamemode survival") && FakeCreative.active()) {
            FakeCreative.set(false);
            ci.cancel();
        }
    }
}
