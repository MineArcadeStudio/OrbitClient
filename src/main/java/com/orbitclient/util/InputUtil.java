package com.orbitclient.util;

import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/** Version-neutral input polling used by modules and keybind settings. */
public final class InputUtil {
	public static final int KEY_LEFT_ALT = GLFW.GLFW_KEY_LEFT_ALT;

	private InputUtil() {
	}

	/**
	 * Anything but RELEASE: mods that answer glfwGetKey from the key events (Ixeris, in Fabulously Optimized) read a
	 * held key as REPEAT once it starts repeating, so checking for PRESS let go of held keys (freelook) after a moment.
	 */
	public static boolean isKeyDown(int key) {
		return GLFW.glfwGetKey(Minecraft.getInstance().getWindow().handle(), key) != GLFW.GLFW_RELEASE;
	}

	//? if >=26.4 {
	/*private static int heldButtons;

	// Called for each mouse button event (MouseHandlerMixin): 26.4 has no way to ask which buttons are held.
	public static void onMouseButton(int button, boolean down) {
		if (button < 0 || button >= 32) return;
		heldButtons = down ? heldButtons | 1 << button : heldButtons & ~(1 << button);
	}
	*///?}

	public static boolean isMouseDown(int button) {
		return GLFW.glfwGetMouseButton(Minecraft.getInstance().getWindow().handle(), button) == GLFW.GLFW_PRESS;
	}
}
