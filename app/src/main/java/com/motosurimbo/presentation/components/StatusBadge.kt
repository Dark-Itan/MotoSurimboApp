package com.motosurimbo.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusBadge(status: String) {
    val (backgroundColor, textColor) = when (status) {
        "Activo" -> Color(0xFFDCFCE7) to Color(0xFF166534)
        "Mantenimiento" -> Color(0xFFFFEDD5) to Color(0xFF9A3412)
        else -> Color.LightGray to Color.DarkGray
    }

    Text(
        text = status.uppercase(),
        fontSize = 10.sp,
        fontWeight = FontWeight.ExtraBold,
        color = textColor,
        modifier = Modifier
            .background(backgroundColor, RoundedCornerShape(99.dp))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}