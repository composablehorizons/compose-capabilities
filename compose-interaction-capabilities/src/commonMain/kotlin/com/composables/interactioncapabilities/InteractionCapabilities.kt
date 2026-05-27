package com.composables.interactioncapabilities

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable

@Stable
public data class InteractionCapabilities(
    val hasTouch: Boolean,
    val hasPointer: Boolean,
    val hasStylus: Boolean,
    val hasKeyboard: Boolean,
)

@Composable
public expect fun currentInteractionCapabilities(): InteractionCapabilities
