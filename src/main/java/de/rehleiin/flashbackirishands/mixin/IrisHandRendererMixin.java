package de.rehleiin.flashbackirishands.mixin;

import de.rehleiin.flashbackirishands.FlashbackBridge;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Iris skips its first-person hand pass while the local player is a spectator, which is always
 * the case inside a Flashback replay. When the camera is spectating a player in first person,
 * allow the hand pass again so hands and held items show up with shaders enabled.
 */
@Pseudo
@Mixin(targets = "net.irisshaders.iris.pathways.HandRenderer", remap = false)
public class IrisHandRendererMixin {
	@Inject(method = "canRender", at = @At("RETURN"), cancellable = true, remap = false, require = 0)
	private void flashbackirishands$allowSpectatorHands(Camera camera, GameRenderer gameRenderer, CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValueZ() || camera.isDetached()) {
			return;
		}
		if (FlashbackBridge.isSpectatingPlayerInReplay()) {
			cir.setReturnValue(true);
		}
	}
}
