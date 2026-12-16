# ComponentKit

Activity 2-D (Lab Activity 3) for ITEW4 - Mobile Programming 2. A small Jetpack Compose component kit with a Material 3 theme, reusable components, and a few animations.

## Screenshots

| Light mode | Dark mode |
| --- | --- |
| <img src="screenshots/01_light_mode.png" width="280" /> | <img src="screenshots/02_dark_mode.png" width="280" /> |

| Dynamic color (Android 12+) | Expanded card |
| --- | --- |
| <img src="screenshots/03_dynamic_color.png" width="280" /> | <img src="screenshots/04_card_expanded.png" width="280" /> |

More screenshots are in the `screenshots` folder.

## What's in the app

**Theme**
- `ui/theme/Color.kt` - light and dark color scheme (seed color `#2E7D32`)
- `ui/theme/Type.kt` - `AppTypography`
- `ui/theme/Shape.kt` - `AppShapes`
- `ui/theme/Theme.kt` - `AppTheme`, with dynamic color on Android 12+ and a switch to turn it off

**Components**
- `KitButton` - filled, tonal, or outlined button with an optional leading icon
- `KitTextField` - outlined text field with label, error message, and optional leading icon
- `StatusChip` - Pending / Active / Done chip
- `KitCard` - expandable card with a trailing slot and a details slot
- `KitRatingBar` - 5-star rating bar (extension component)
- `ProductCard` - product card with an image slot and an optional badge slot
- `PriceTag` - price with optional old price and highlighted style
- `SelectableChip` - filter chip that animates its color and corner radius

**Screen**
- `ComponentShowcaseScreen` - holds the screen state (name, expanded, status, rating, filters) and shows all the components together

Previews for light and dark mode are in `ThemePreviews.kt`.

## Animations
- Status chip color fades when the status changes (`animateColorAsState`)
- Card arrow rotates and the details slide/fade in and out (`animateFloatAsState`, `AnimatedVisibility`)
- Filter panel opens and closes with `AnimatedVisibility`
- Selectable chip animates its background color and corner radius with `updateTransition`

## How to run
1. Open the project in Android Studio.
2. Let Gradle sync finish.
3. Run the `app` configuration on an emulator or device (minSdk 24).

Dynamic color only works on Android 12 (API 31) and above. On older versions the app uses the colors from `Color.kt`.
