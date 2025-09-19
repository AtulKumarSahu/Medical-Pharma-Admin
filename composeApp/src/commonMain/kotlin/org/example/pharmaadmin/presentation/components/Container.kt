package com.example.medicalpharma.presentation.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Container(
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.White,
    isScrollable: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(8.dp),
    content: @Composable ColumnScope.() -> Unit
) {


    val baseModifier = modifier
        .fillMaxSize()
        .background(backgroundColor)
        .padding(contentPadding)

    if (isScrollable) {
        Column(
            modifier = baseModifier.verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
            content = content
        )
    } else {
        Column(
            modifier = baseModifier,
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
            content = content
        )
    }
}
