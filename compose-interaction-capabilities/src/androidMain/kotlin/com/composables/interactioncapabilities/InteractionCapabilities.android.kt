package com.composables.interactioncapabilities

import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.view.InputDevice
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
public actual fun currentInteractionCapabilities(): InteractionCapabilities {
    val context = LocalContext.current
    return remember(context) {
        context.detectInteractionCapabilities()
    }
}

private fun Context.detectInteractionCapabilities(): InteractionCapabilities {
    return runCatching {
        InteractionCapabilities(
            hasTouch = packageManager.hasTouchCapability(),
            hasPointer = hasPointerDevice(),
            hasKeyboard = hasHardwareKeyboard(),
        )
    }.getOrDefault(AndroidFallbackInteractionCapabilities)
}

private val AndroidFallbackInteractionCapabilities = InteractionCapabilities(
    hasTouch = true,
    hasPointer = false,
    hasKeyboard = false,
)

private fun PackageManager.hasTouchCapability(): Boolean {
    return hasSystemFeature(PackageManager.FEATURE_TOUCHSCREEN) ||
        hasSystemFeature(PackageManager.FEATURE_FAKETOUCH)
}

private fun hasPointerDevice(): Boolean {
    return InputDevice.getDeviceIds()
        .asSequence()
        .mapNotNull(InputDevice::getDevice)
        .any { device ->
            device.supportsSource(InputDevice.SOURCE_MOUSE) ||
                device.supportsSource(InputDevice.SOURCE_MOUSE_RELATIVE) ||
                device.supportsSource(InputDevice.SOURCE_TOUCHPAD) ||
                device.supportsSource(InputDevice.SOURCE_STYLUS)
        }
}

private fun Context.hasHardwareKeyboard(): Boolean {
    if (resources.configuration.keyboard != Configuration.KEYBOARD_NOKEYS) {
        return true
    }

    return InputDevice.getDeviceIds()
        .asSequence()
        .mapNotNull(InputDevice::getDevice)
        .any { device -> device.keyboardType == InputDevice.KEYBOARD_TYPE_ALPHABETIC }
}

private fun InputDevice.supportsSource(source: Int): Boolean {
    return sources and source == source
}
