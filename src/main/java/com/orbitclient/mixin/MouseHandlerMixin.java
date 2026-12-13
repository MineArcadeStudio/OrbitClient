package com.orbitclient.mixin;

import com.orbitclient.module.mechanics.ZoomModule;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {
	/** While zooming, the scroll wheel changes the zoom instead of the hotbar slot. */
	@Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
	private void orbit$scrollZoom(long window, double horizontal, double vertical, CallbackInfo ci) {
		if (ZoomModule.onScroll(vertical)) ci.cancel();
	}

	//? if >=26.4 {
	/*// 26.4 no longer tells which mouse buttons are held: Orbit follows the button events itself.
	@Inject(method = "onButton", at = @At("HEAD"))
	private void orbit$trackButton(long window, net.minecraft.client.input.MouseButtonInfo info, int action, CallbackInfo ci) {
		com.orbitclient.util.InputUtil.onMouseButton(info.button(), action != 0);
	}
	*///?}
}
