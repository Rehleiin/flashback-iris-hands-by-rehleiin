package de.rehleiin.flashbackirishands;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Small reflective bridge to Flashback, so this mod does not need Flashback on the compile classpath
 * and simply does nothing if Flashback's API ever changes.
 */
public final class FlashbackBridge {
	private static final Logger LOGGER = LoggerFactory.getLogger("flashback-iris-hands");

	private static final MethodHandle IS_IN_REPLAY;
	private static final MethodHandle GET_SPECTATING_PLAYER;

	static {
		MethodHandle isInReplay = null;
		MethodHandle getSpectatingPlayer = null;
		try {
			Class<?> flashback = Class.forName("com.moulberry.flashback.Flashback");
			MethodHandles.Lookup lookup = MethodHandles.publicLookup();
			isInReplay = lookup.unreflect(flashback.getMethod("isInReplay"));
			getSpectatingPlayer = lookup.unreflect(flashback.getMethod("getSpectatingPlayer"));
		} catch (ReflectiveOperationException | LinkageError e) {
			LOGGER.warn("Could not hook into Flashback, spectator hands with shaders will stay disabled", e);
		}
		IS_IN_REPLAY = isInReplay;
		GET_SPECTATING_PLAYER = getSpectatingPlayer;
	}

	private FlashbackBridge() {
	}

	/** @return true while a Flashback replay is open and the camera is spectating a player. */
	public static boolean isSpectatingPlayerInReplay() {
		if (IS_IN_REPLAY == null || GET_SPECTATING_PLAYER == null) {
			return false;
		}
		try {
			return (boolean) IS_IN_REPLAY.invoke() && GET_SPECTATING_PLAYER.invoke() != null;
		} catch (Throwable t) {
			return false;
		}
	}
}
