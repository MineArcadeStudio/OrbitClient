package com.orbitclient.mixin;

//? if <26.4
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
//? if >=26.4
/*import org.spongepowered.asm.mixin.Mutable;*/

/** The hurt-tint texture, recolored by Hit Color. */
@Mixin(OverlayTexture.class)
public interface OverlayTextureAccessor {
	//? if >=26.4 {
	/*// 26.4 keeps only a view of a texture it has already closed, so Hit Color swaps in a texture of its own.
	@Accessor("textureView")
	com.mojang.renderpearl.api.textures.GpuTextureView orbit$textureView();

	@Mutable
	@Accessor("textureView")
	void orbit$setTextureView(com.mojang.renderpearl.api.textures.GpuTextureView view);
	*///?} else {
	@Accessor("texture")
	DynamicTexture orbit$texture();
	//?}
}
