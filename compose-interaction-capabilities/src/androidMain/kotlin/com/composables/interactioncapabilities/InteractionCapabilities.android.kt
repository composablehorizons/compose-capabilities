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
    return InteractionCapabilities(
        hasTouch = packageManager.hasTouchCapability(),
        hasPointer = hasPointerDevice(),
        hasStylus = hasStylusDevice(),
        hasKeyboard = hasHardwareKeyboard(),
    )
}

private fun PackageManager.hasTouchCapability(): Boolean {
    return hasSystemFeature(PackageManager.FEATURE_TOUCHSCREEN) ||
        hasSystemFeature(PackageManager.FEATURE_FAKETOUCH)
}

private fun hasPointerDevice(): Boolean {
    return currentInputDevices()
        .any { device ->
            device.supportsSource(InputDevice.SOURCE_MOUSE) ||
                device.supportsSource(InputDevice.SOURCE_MOUSE_RELATIVE) ||
                device.supportsSource(InputDevice.SOURCE_TOUCHPAD)
        }
}

private fun hasStylusDevice(): Boolean {
    return currentInputDevices()
        .any { device -> device.supportsSource(InputDevice.SOURCE_STYLUS) }
}

private fun Context.hasHardwareKeyboard(): Boolean {
    if (resources.configuration.keyboard != Configuration.KEYBOARD_NOKEYS) {
        return true
    }

    return currentInputDevices()
        .any { device -> !device.isVirtual && device.keyboardType == InputDevice.KEYBOARD_TYPE_ALPHABETIC }
}

private fun currentInputDevices(): Sequence<InputDevice> {
    return InputDevice.getDeviceIds()
        .asSequence()
        .mapNotNull(InputDevice::getDevice)
}

private fun InputDevice.supportsSource(source: Int): Boolean {
    return sources and source == source
}
