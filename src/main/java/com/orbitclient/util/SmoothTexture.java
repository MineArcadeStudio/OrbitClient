package com.orbitclient.util;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
//? if >=26.4 {
/*import com.mojang.renderpearl.api.textures.GpuSampler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import java.nio.file.Path;
*///?} else
import net.minecraft.client.renderer.texture.DynamicTexture;

/** A texture sampled with linear filtering, so it stays smooth when drawn slightly scaled or rotated. */
//? if >=26.4 {
/*public class SmoothTexture implements TextureProvider<SmoothTexture.Contents, TextureResources> {
	// 26.4 registers textures through providers. Minecraft frees a provider's texture and asks for it again on
	// every resource reload (F3 + T, a resource pack change), so the image is kept here, as DynamicTexture kept
	// it, and uploaded each time. It is closed once the texture is released and not asked for again.
	public record Contents() implements TextureProvider.IntermediaryResources {
		@Override
		public void close() {
		}
	}

	private final String name;
	private final NativeImage image;
	private final GpuSampler sampler;
	private TextureResources current;
	private boolean closed;

	public SmoothTexture(String name, NativeImage image) {
		this(name, image, true);
	}

	public SmoothTexture(String name, NativeImage image, boolean smooth) {
		this(name, image, RenderSystem.getSamplerCache().getClampToEdge(smooth ? FilterMode.LINEAR : FilterMode.NEAREST));
	}

	protected SmoothTexture(String name, NativeImage image, GpuSampler sampler) {
		this.name = name;
		this.image = image;
		this.sampler = sampler;
	}

	// The kept image; call upload() after changing it.
	public NativeImage getPixels() {
		return image;
	}

	public void upload() {
		if (current != null) image.writeToGpuTexture(RenderSystem.getDevice().createCommandEncoder(), current.texture());
	}

	@Override
	public Contents prepareState(ResourceManager resources, Identifier id) {
		return new Contents();
	}

	@Override
	public Contents missingState() {
		return new Contents();
	}

	@Override
	public TextureResources createTexture(Contents contents, Identifier id) {
		current = TextureResources.from2dImage(() -> "orbit " + name, image, sampler);
		return current;
	}

	@Override
	public void dumpContents(Identifier id, Path dir, TextureResources texture) {
		texture.dumpContents(id, dir);
	}

	@Override
	public void releaseTexture(TextureResources texture) {
		texture.close();
		if (texture == current) current = null;
		// A reload asks for the texture again straight away; if nothing has by the next task, it was released.
		Minecraft.getInstance().execute(() -> {
			if (current == null && !closed) {
				closed = true;
				image.close();
			}
		});
	}
}
*///?} else {
public final class SmoothTexture extends DynamicTexture {
	public SmoothTexture(String name, NativeImage image) {
		super(() -> "orbit " + name, image);
		this.sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
	}
}
//?}
