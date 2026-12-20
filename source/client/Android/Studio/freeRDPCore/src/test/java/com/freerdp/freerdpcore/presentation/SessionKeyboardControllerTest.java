/*
   This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0.
   If a copy of the MPL was not distributed with this file, You can obtain one at
   https://mozilla.org/MPL/2.0/.
 */

package com.freerdp.freerdpcore.presentation;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class SessionKeyboardControllerTest
{
	@Test public void systemShortcutCaptureRequiresFocusAndLiveTransport()
	{
		RecordingOwner owner = new RecordingOwner();
		SessionKeyboardController controller = new SessionKeyboardController(owner);
		controller.onResume();
		controller.onWindowFocusChanged(true);
		assertTrue(owner.keyboardActive);
		assertFalse(owner.captureEnabled);

		int focusUpdates = owner.focusUpdates;
		controller.onTransportReady();
		assertTrue(owner.captureEnabled);
		assertEquals(focusUpdates, owner.focusUpdates);

		controller.onWindowFocusChanged(false);
		assertFalse(owner.captureEnabled);
		controller.onWindowFocusChanged(true);
		assertTrue(owner.captureEnabled);

		controller.onPause();
		assertFalse(owner.captureEnabled);
		controller.onWindowFocusChanged(true);
		assertFalse(owner.captureEnabled);
		controller.onResume();
		assertTrue(owner.captureEnabled);
	}

	@Test public void captureEndsWithTransportAndReturnsOnlyAfterRebind()
	{
		RecordingOwner owner = new RecordingOwner();
		SessionKeyboardController controller = new SessionKeyboardController(owner);
		controller.onTransportReady();
		controller.onWindowFocusChanged(true);
		assertFalse(owner.captureEnabled);
		controller.onResume();
		assertTrue(owner.captureEnabled);

		controller.onTransportClosed();
		assertFalse(owner.captureEnabled);
		controller.refresh();
		assertFalse(owner.captureEnabled);
		controller.onTransportReady();
		assertTrue(owner.captureEnabled);

		controller.onDestroy();
		controller.refresh();
		assertFalse(owner.captureEnabled);
	}

	private static final class RecordingOwner implements SessionKeyboardController.Owner
	{
		boolean keyboardActive;
		boolean captureEnabled;
		int focusUpdates;

		@Override public void onKeyboardActiveChanged(boolean active)
		{
			focusUpdates++;
			keyboardActive = active;
		}

		@Override public void setSystemShortcutCapture(boolean enabled)
		{
			captureEnabled = enabled;
		}

		@Override public void detachKeyboardSession(boolean sendKeyUps)
		{
			assertFalse(captureEnabled);
		}
	}
}
