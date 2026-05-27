package com.composables.interactioncapabilities.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composables.interactioncapabilities.InteractionCapabilities
import com.composables.interactioncapabilities.currentInteractionCapabilities

@Composable
fun DemoApp() {
    val capabilities = currentInteractionCapabilities()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FA))
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            BasicText(
                text = "Interaction Capabilities",
                style = TextStyle(
                    color = Color(0xFF111827),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                ),
            )

            BasicText(
                text = "Current environment",
                style = TextStyle(
                    color = Color(0xFF6B7280),
                    fontSize = 14.sp,
                ),
            )

            Spacer(Modifier.height(4.dp))

            CapabilityRow(label = "Touch", enabled = capabilities.hasTouch)
            CapabilityRow(label = "Pointer", enabled = capabilities.hasPointer)
            CapabilityRow(label = "Stylus", enabled = capabilities.hasStylus)
            CapabilityRow(label = "Keyboard", enabled = capabilities.hasKeyboard)

            Spacer(Modifier.height(4.dp))

            BasicText(
                text = "Raw: ${capabilities.toDebugString()}",
                style = TextStyle(
                    color = Color(0xFF374151),
                    fontSize = 13.sp,
                ),
            )
        }
    }
}

@Composable
private fun CapabilityRow(
    label: String,
    enabled: Boolean,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFFF3F4F6))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BasicText(
            text = label,
            style = TextStyle(
                color = Color(0xFF111827),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
            ),
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(10.dp)
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(if (enabled) Color(0xFF15803D) else Color(0xFF9CA3AF)),
            )

            Spacer(Modifier.width(8.dp))

            BasicText(
                text = enabled.toString(),
                style = TextStyle(
                    color = if (enabled) Color(0xFF166534) else Color(0xFF4B5563),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                ),
            )
        }
    }
}

private fun InteractionCapabilities.toDebugString(): String {
    return "InteractionCapabilities(hasTouch=$hasTouch, hasPointer=$hasPointer, hasStylus=$hasStylus, hasKeyboard=$hasKeyboard)"
}
