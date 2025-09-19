package com.example.pharmaadmin.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp

@Composable
fun CSearchBar() {
    var text by remember { mutableStateOf("") }

    CInput(
        value = text,
        onValueChange = { text = it },
        placeholder = "Search",
        leadingIcon = Icons.Default.Search,
        modifier = Modifier
            .clip(RoundedCornerShape(25.dp)) // border को override करेगा
            .border(2.dp, Color.Blue, RoundedCornerShape(25.dp))
            .background(Color(0xFFE3F2FD))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}

