/*
   This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0.
   If a copy of the MPL was not distributed with this file, You can obtain one at
   https://mozilla.org/MPL/2.0/.
 */

package com.freerdp.freerdpcore.presentation;

import android.Manifest;
import android.app.Activity;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;

import java.lang.reflect.Method;

/** Requests system shortcut delivery to the session's normal Android key dispatcher. */
final class SystemShortcutCapture
{
	private static final String TAG = "FreeRDP.ShortcutCapture";

	private enum Backend { NONE, ANDROID, SAMSUNG }

	private final Activity activity;
	private Backend backend = Backend.NONE;
	private boolean requested;

	SystemShortcutCapture(Activity activity)
	{
		this.activity = activity;
	}

	void setEnabled(boolean enabled)
	{
		if (requested == enabled)
			return;
		requested = enabled;

		if (!enabled)
		{
			if (backend == Backend.ANDROID)
				requestAndroidCapture(false);
			else if (backend == Backend.SAMSUNG)
				requestSamsungCapture(false);
			backend = Backend.NONE;
			return;
		}

		if (requestAndroidCapture(true))
			backend = Backend.ANDROID;
		else if (requestSamsungCapture(true))
			backend = Backend.SAMSUNG;
	}

	private boolean requestAndroidCapture(boolean enabled)
	{
		if (Build.VERSION.SDK_INT < Build.VERSION_CODES.BAKLAVA ||
		    Build.VERSION.SDK_INT_FULL < Build.VERSION_CODES_FULL.BAKLAVA_1 ||
		    activity.checkSelfPermission(Manifest.permission.CAPTURE_KEYBOARD) !=
		        PackageManager.PERMISSION_GRANTED)
			return false;

		try
		{
			Window window = activity.getWindow();
			WindowManager.LayoutParams attributes = window.getAttributes();
			attributes.setKeyboardCaptureEnabled(enabled);
			window.setAttributes(attributes);
			Log.i(TAG, "Android keyboard capture requested: " + enabled);
			return true;
		}
		catch (RuntimeException | LinkageError error)
		{
			Log.w(TAG, "Android keyboard capture request failed", error);
			return false;
		}
	}

	private boolean requestSamsungCapture(boolean enabled)
	{
		// Samsung DeX exposes this vendor API on some firmware versions. It is
		// optional, so unsupported devices continue through the usual key paths.
		try
		{
			Class<?> managerClass = Class.forName("com.samsung.android.view.SemWindowManager");
			Object manager = managerClass.getMethod("getInstance").invoke(null);
			if (manager == null)
				return false;
			Method request = managerClass.getDeclaredMethod("requestMetaKeyEvent",
			    ComponentName.class, boolean.class);
			request.invoke(manager, activity.getComponentName(), enabled);
			Log.i(TAG, "Samsung keyboard capture requested: " + enabled);
			return true;
		}
		catch (ClassNotFoundException ignored)
		{
			return false;
		}
		catch (ReflectiveOperationException | RuntimeException | LinkageError error)
		{
			Log.w(TAG, "Samsung keyboard capture request failed", error);
			return false;
		}
	}
}
