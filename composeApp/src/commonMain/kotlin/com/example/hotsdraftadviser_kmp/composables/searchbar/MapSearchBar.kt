package com.example.hotsdraftadviser_kmp.composables.searchbar

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapSearchBar(
    modifier: Modifier = Modifier,
    searchQuery: String,
    updateMapsSearchQuery: (String) -> Unit,
    label: String = "Nach Karte suchen..."
) {
    TextField(
        value = searchQuery,
        onValueChange = { newText ->
            updateMapsSearchQuery(newText)
        },
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(10.dp)),
        placeholder = {
            Text(
                text = label,
                color = Color(0xFF94A3B8),
                fontSize = 14.sp
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color(0xFF94A3B8)
            )
        },
        trailingIcon = {
            if (searchQuery.isNotEmpty()) {
                Icon(
                    imageVector = Icons.Filled.Clear,
                    contentDescription = "Clear text",
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.clickable {
                        updateMapsSearchQuery("")
                    }
                )
            }
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFF131B2A),
            unfocusedContainerColor = Color(0xFF131B2A),
            disabledContainerColor = Color(0xFF131B2A),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        shape = RoundedCornerShape(10.dp),
        singleLine = true
    )
}

@Preview
@Composable
private fun ChampSearchBarPreview() {
    Row {
        MapSearchBar(
            searchQuery = "Alterac",
            updateMapsSearchQuery = {},
            modifier = Modifier.weight(1f),
            label = "Nach Karte suchen..."
        )
    }
}
