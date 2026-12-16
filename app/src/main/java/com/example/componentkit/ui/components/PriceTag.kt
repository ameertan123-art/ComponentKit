package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

// Price display with an optional old price and highlighted style.
@Composable
fun PriceTag(
    price: String,
    modifier: Modifier = Modifier,
    originalPrice: String? = null,
    highlighted: Boolean = false
) {
    Row(modifier = modifier, verticalAlignment = Alignment.Bottom) {
        if (highlighted) {
            val container = MaterialTheme.colorScheme.primaryContainer
            Surface(
                color = container,
                contentColor = contentColorFor(container),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = price,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        } else {
            Text(
                text = price,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        if (originalPrice != null) {
            Text(
                text = originalPrice,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textDecoration = TextDecoration.LineThrough,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}
