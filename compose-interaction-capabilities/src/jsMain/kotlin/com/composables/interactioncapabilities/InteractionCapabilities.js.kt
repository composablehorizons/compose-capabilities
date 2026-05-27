package com.composables.interactioncapabilities

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.browser.window
import org.w3c.dom.MediaQueryList
import org.w3c.dom.events.EventListener

@Composable
public actual fun currentInteractionCapabilities(): InteractionCapabilities {
    val coarsePointer = rememberMediaQuery("(any-pointer: coarse)")
    val finePointer = rememberMediaQuery("(any-pointer: fine)")

    return InteractionCapabilities(
        hasTouch = coarsePointer,
        hasPointer = finePointer,
        hasStylus = false,
        hasKeyboard = true,
    )
}

@Composable
private fun rememberMediaQuery(query: String): Boolean {
    val mediaQueryList = remember(query) { window.matchMedia(query) }
    var matches by remember(mediaQueryList) { mutableStateOf(mediaQueryList.matches) }

    DisposableEffect(mediaQueryList) {
        val listener = EventListener {
            matches = mediaQueryList.matches
        }

        mediaQueryList.addChangeListener(listener)

        onDispose {
            mediaQueryList.removeChangeListener(listener)
        }
    }

    return matches
}

private fun MediaQueryList.addChangeListener(listener: EventListener) {
    try {
        addEventListener("change", listener)
    } catch (_: Throwable) {
        addListener(listener)
    }
}

private fun MediaQueryList.removeChangeListener(listener: EventListener) {
    try {
        removeEventListener("change", listener)
    } catch (_: Throwable) {
        removeListener(listener)
    }
}
