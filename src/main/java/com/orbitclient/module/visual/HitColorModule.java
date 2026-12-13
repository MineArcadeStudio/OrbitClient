package com.orbitclient.module.visual;

import com.orbitclient.mixin.OverlayTextureAccessor;
import com.orbitclient.module.Category;
import com.orbitclient.module.Module;
import com.orbitclient.setting.ColorSetting;
import net.minecraft.client.Minecraft;
//? if <26.4
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.world.item.Items;

/**
 * Changes the tint entities flash when they're hurt. The tint comes from a small overlay texture
 * whose top half is the hurt color; this rewrites those pixels.
 */
public class HitColorModule extends Module {
	private static final int VANILLA = 0xB2FF0000;
	private final ColorSetting color;
	private int applied = VANILLA;
	//? if >=26.4 {
	/*// Orbit's own copy of the hurt-tint texture: Minecraft closes its texture once it's filled.
	private com.mojang.renderpearl.api.textures.GpuTexture texture;
	private net.minecraft.client.renderer.texture.OverlayTexture swappedInto;
	*///?}

	public HitColorModule() {
		super("Hit Color", "Changes the color entities flash when you hit them.", Category.MECHANIC);
		setIcon(Items.RED_DYE);
		color = add(new ColorSetting("Color", 0x9955AAFF));
	}

	@Override
	public void onTick() {
		write(color.getColor());
	}

	@Override
	protected void onDisable() {
		write(VANILLA);
	}

	private void write(int argb) {
		if (argb == applied) return;
		Minecraft mc = Minecraft.getInstance();
		if (mc.gameRenderer == null) return;
		//? if >=26.4 {
		/*// 26.4 keeps no copy of the image: the whole 16x16 texture is written again, the bottom half as Minecraft
		// makes it (white, fading out to the right).
		var overlay = mc.gameRenderer.overlayTexture();
		var device = com.mojang.blaze3d.systems.RenderSystem.getDevice();
		if (swappedInto != overlay) {
			// Same texture as Minecraft's ("Entity Color Overlay"), kept open so it can be written again.
			texture = device.createTexture(() -> "Orbit hit color", 5, com.mojang.renderpearl.api.GpuFormat.RGBA8_UNORM, 16, 16, 1, 1);
			var accessor = (OverlayTextureAccessor) overlay;
			var old = accessor.orbit$textureView();
			accessor.orbit$setTextureView(device.createTextureView(texture));
			old.close();
			swappedInto = overlay;
		}
		try (var pixels = new com.mojang.blaze3d.platform.NativeImage(16, 16, false)) {
			for (int y = 0; y < 16; y++) {
				for (int x = 0; x < 16; x++) {
					pixels.setPixel(x, y, y < 8 ? argb : net.minecraft.util.ARGB.white((int) ((1f - x / 15f * 0.75f) * 255f)));
				}
			}
			pixels.writeToGpuTexture(device.createCommandEncoder(), texture);
		}
		*///?} else {
		DynamicTexture texture = ((OverlayTextureAccessor) mc.gameRenderer.overlayTexture()).orbit$texture();
		var pixels = texture.getPixels();
		if (pixels == null) return;
		for (int y = 0; y < 8; y++) for (int x = 0; x < 16; x++) pixels.setPixel(x, y, argb);
		texture.upload();
		//?}
		applied = argb;
	}
}
