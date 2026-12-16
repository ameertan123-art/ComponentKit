package com.example.componentkit.ui.showcase

import android.os.Build
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitButtonStyle
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitRatingBar
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.PriceTag
import com.example.componentkit.ui.components.ProductCard
import com.example.componentkit.ui.components.SelectableChip
import com.example.componentkit.ui.components.Status
import com.example.componentkit.ui.components.StatusChip

// Showcase screen. All screen state lives here and is passed down to the components.
@Composable
fun ComponentShowcaseScreen(
    useDynamic: Boolean,
    onDynamicChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    // screen state
    var name by rememberSaveable { mutableStateOf("") }
    var expanded by rememberSaveable { mutableStateOf(false) }
    var status by rememberSaveable { mutableStateOf(Status.Pending) }

    // state for the rating bar and filter chips
    var rating by rememberSaveable { mutableIntStateOf(0) }
    var filtersVisible by rememberSaveable { mutableStateOf(false) }
    var selectedFilter by rememberSaveable { mutableStateOf("All") }
    val filters = listOf("All", "Audio", "Accessories", "Sale")

    val dynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    Scaffold(modifier = modifier) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Component Kit", style = MaterialTheme.typography.headlineMedium)

            // dynamic color switch (state is in MainActivity)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Dynamic color", Modifier.weight(1f))
                Switch(
                    checked = useDynamic && dynamicSupported,
                    onCheckedChange = onDynamicChange,
                    enabled = dynamicSupported
                )
            }

            // name field with a 20 character limit
            KitTextField(
                value = name,
                onValueChange = { name = it },
                label = "Your name",
                leadingIcon = Icons.Filled.Person,
                errorMessage = if (name.length > 20) "Maximum 20 characters" else null
            )

            // cycle the status: Pending -> Active -> Done
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton("Next status", onClick = {
                    status = Status.entries[(status.ordinal + 1) % Status.entries.size]
                })
                KitButton(
                    text = "Reset",
                    onClick = { status = Status.Pending },
                    style = KitButtonStyle.Outlined
                )
            }

            // expandable card with the status chip on the right
            KitCard(
                title = "Lab 2-D",
                subtitle = "Tap to see details",
                expanded = expanded,
                onExpandedChange = { expanded = it },
                trailing = { StatusChip(status) }
            ) {
                Text("Hello, ${name.ifBlank { "student" }}! This card reads only from MaterialTheme.")
            }

            HorizontalDivider()

            // rating bar
            Text("Your rating", style = MaterialTheme.typography.titleMedium)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitRatingBar(rating = rating, onRatingChange = { rating = it })
                Text(
                    text = if (rating == 0) "Tap a star to rate" else "$rating / 5",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // filter button + animated filter panel
            KitButton(
                text = if (filtersVisible) "Hide filters" else "Filter",
                onClick = { filtersVisible = !filtersVisible },
                leadingIcon = Icons.Filled.FilterList,
                style = KitButtonStyle.Tonal
            )
            AnimatedVisibility(
                visible = filtersVisible,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Filter by category", style = MaterialTheme.typography.labelLarge)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            filters.forEach { filter ->
                                SelectableChip(
                                    selected = selectedFilter == filter,
                                    label = filter,
                                    onToggle = { selectedFilter = filter }
                                )
                            }
                        }
                        Text(
                            text = if (selectedFilter == "All") {
                                "Showing all products"
                            } else {
                                "Showing: $selectedFilter"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // product card (image + badge slots) and price tag
            Text("Product preview", style = MaterialTheme.typography.titleMedium)
            ProductCard(
                title = "Wireless Earbuds",
                price = "\u20B11,299",
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                badge = { StatusChip(status = status) },
                image = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Headphones,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(56.dp)
                        )
                    }
                }
            )
            PriceTag(
                price = "\u20B11,299",
                originalPrice = "\u20B11,999",
                highlighted = true
            )
        }
    }
}
