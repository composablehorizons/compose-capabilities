package com.composables.interactioncapabilities

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import java.awt.GraphicsEnvironment
import java.awt.MouseInfo
import java.awt.Toolkit

@Composable
public actual fun currentInteractionCapabilities(): InteractionCapabilities {
    return remember {
        detectJvmInteractionCapabilities()
    }
}

private fun detectJvmInteractionCapabilities(): InteractionCapabilities {
    if (GraphicsEnvironment.isHeadless()) {
        return InteractionCapabilities(
            hasTouch = false,
            hasPointer = false,
            hasStylus = false,
            hasKeyboard = false,
        )
    }

    return InteractionCapabilities(
        hasTouch = false,
        hasPointer = hasPointerInput(),
        hasStylus = false,
        hasKeyboard = hasKeyboardInput(),
    )
}

private fun hasPointerInput(): Boolean {
    return runCatching {
        MouseInfo.getPointerInfo() != null || MouseInfo.getNumberOfButtons() > 0
    }.getOrDefault(false)
}

private fun hasKeyboardInput(): Boolean {
    return runCatching {
        Toolkit.getDefaultToolkit() != null
    }.getOrDefault(false)
}
