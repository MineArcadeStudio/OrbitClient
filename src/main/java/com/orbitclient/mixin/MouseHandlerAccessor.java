package com.orbitclient.mixin;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** 26.4 only (added by OrbitMixinPlugin): the mouse position, which it no longer makes public. */
@Mixin(MouseHandler.class)
public interface MouseHandlerAccessor {
	@Accessor("xpos")
	double orbit$xpos();

	@Accessor("ypos")
	double orbit$ypos();
}
