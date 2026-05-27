package com.composables.interactioncapabilities

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import platform.Foundation.NSNotificationCenter
import platform.Foundation.NSOperationQueue
import platform.GameController.GCKeyboard
import platform.GameController.GCKeyboardDidConnectNotification
import platform.GameController.GCKeyboardDidDisconnectNotification

@Composable
public actual fun currentInteractionCapabilities(): InteractionCapabilities {
    var hasHardwareKeyboard by remember {
        mutableStateOf(GCKeyboard.coalescedKeyboard != null)
    }

    DisposableEffect(Unit) {
        val notificationCenter = NSNotificationCenter.defaultCenter
        val connectObserver = notificationCenter.addObserverForName(
            name = GCKeyboardDidConnectNotification,
            `object` = null,
            queue = NSOperationQueue.mainQueue,
        ) {
            hasHardwareKeyboard = true
        }
        val disconnectObserver = notificationCenter.addObserverForName(
            name = GCKeyboardDidDisconnectNotification,
            `object` = null,
            queue = NSOperationQueue.mainQueue,
        ) {
            hasHardwareKeyboard = GCKeyboard.coalescedKeyboard != null
        }

        onDispose {
            notificationCenter.removeObserver(connectObserver)
            notificationCenter.removeObserver(disconnectObserver)
        }
    }

    return InteractionCapabilities(
        hasTouch = true,
        hasPointer = false,
        hasStylus = false,
        hasKeyboard = hasHardwareKeyboard,
    )
}
