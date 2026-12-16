package com.example.componentkit.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

// Shows the preview in light and dark mode.
@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "Juan",
                onValueChange = {},
                label = "Your name",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldErrorPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "Juan Dela Cruz Dela Cruz",
                onValueChange = {},
                label = "Your name",
                errorMessage = "Maximum 20 characters",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(status = Status.Pending)
                StatusChip(status = Status.Active)
                StatusChip(status = Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitCard(
                    title = "Collapsed card",
                    subtitle = "Tap to see details",
                    expanded = false,
                    onExpandedChange = {},
                    trailing = { StatusChip(status = Status.Pending) }
                ) {
                    Text("This text is hidden while the card is collapsed.")
                }
                KitCard(
                    title = "Expanded card",
                    subtitle = "Tap to collapse",
                    expanded = true,
                    onExpandedChange = {},
                    trailing = { StatusChip(status = Status.Done) }
                ) {
                    Text("Hello, student! This card reads only from MaterialTheme.")
                }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitRatingBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                KitRatingBar(rating = 3, onRatingChange = {})
                KitRatingBar(rating = 5, onRatingChange = {})
                KitRatingBar(rating = 0, onRatingChange = {})
            }
        }
    }
}
