# Design System: versePlay（超越播放器）

## 1. Visual Theme & Atmosphere

versePlay（超越播放器）is a refined, cinematic local video library and player for Android. Its visual atmosphere balances **calm architectural precision** with **tactile, spring-driven responsiveness** — thumbnails and video titles stay the visual heroes while surfaces, badges, and transitions feel alive and deliberate.

- **Adaptive Dual Theme:** Automatically adapts to system Light and Dark modes with calibrated contrast and zero pure-black surfaces.
- **Light Mode Atmosphere:** Crisp cool-slate canvas with layered pure-white cards, whisper-thin structural borders, and a deep cinematic cobalt accent.
- **Dark Mode Atmosphere:** Deep obsidian-slate darkroom canvas with elevated charcoal-blue surfaces, subtle hairline borders, and a luminous cinema-blue accent.
- **Density:** Daily App Balanced (5/10) — spacious enough for effortless one-handed browsing, structured enough to scan large local libraries quickly.
- **Motion Intensity:** Fluid Tactile Spring (7/10) — crisp, spring-physics micro-interactions that confirm every tap, filter switch, layout toggle, and selection without delaying playback.

---

## 2. Color Palette & Roles

### Light Mode
- **Cool Slate Canvas** (`#F3F6FA`) — Primary screen background
- **Pure Card Surface** (`#FFFFFF`) — Video cards, search bar, and elevated containers
- **Soft Tint Surface** (`#EBF0F6`) — Unselected chips, thumbnail placeholders, subtle fills
- **Cinematic Cobalt** (`#1A56A0`) — Single primary accent for active tabs, progress bars, selection borders, and primary actions
- **Cobalt Mist Container** (`#D8E8FC`) — Selected folder chip fill, selected card tint
- **Deep Cobalt Ink** (`#0B2A52`) — Text and icons on Cobalt Mist containers
- **Charcoal Ink** (`#141C26`) — Primary headings and video titles
- **Muted Slate** (`#5A6778`) — Secondary metadata (duration, file size, dates)
- **Whisper Border** (`#DFE6EE`) — 1dp hairline card and chip borders
- **Amber Badge Tint** (`#FFF0DC`) / **Amber Ink** (`#8A4B08`) — Sparingly used for 4K / HLS quality badges
- **Muted Crimson** (`#C22727`) — Destructive actions and error states

### Dark Mode
- **Obsidian Slate Canvas** (`#0E1217`) — Primary screen background (never pure `#000000`)
- **Charcoal Card Surface** (`#161C24`) — Video cards, search bar, and navigation containers
- **Elevated Slate Surface** (`#1F2733`) — Active inputs, dropdowns, thumbnail placeholders
- **Luminous Cinema Blue** (`#5E9EFF`) — Single primary accent for dark mode active states, progress bars, and selection highlights
- **Deep Blue Container** (`#1B3152`) — Selected folder chip fill and selected card tint
- **Ice Blue Ink** (`#D6E7FF`) — Text and icons on Deep Blue containers
- **Off-White Ink** (`#ECF1F7`) — Primary headings and video titles
- **Cool Ash** (`#8F9CAD`) — Secondary metadata and inactive icons
- **Night Hairline Border** (`#26303E`) — Subtle 1dp structural card borders
- **Warm Amber Dark Tint** (`#362714`) / **Soft Amber Ink** (`#F6B96E`) — 4K / HLS quality badges in dark mode
- **Soft Coral Error** (`#F26B6B`) — Destructive actions and error states

---

## 3. Typography Rules

- **Font Family:** Platform modern geometric sans-serif (`Roboto Flex` / system sans-serif) with tight display tracking and clean CJK legibility.
- **Scale Hierarchy:**
  - **Screen / Selection Title:** 18sp SemiBold, tight tracking (`-0.2sp`)
  - **Video Card Title (List):** 15sp SemiBold, 20sp line-height, max 2 lines with ellipsis
  - **Video Card Title (Grid):** 14sp Medium, 19sp line-height, max 2 lines with ellipsis
  - **Filter Chips & Actions:** 13sp Medium
  - **Metadata & Badges:** 11sp–12sp Medium with **tabular numerals** (`fontFeatureSettings = "tnum"`) so durations and file sizes align cleanly.

---

## 4. Component Stylings (Home Video Library)

- **Top Search & Action Bar:**
  - Full-width horizontal bar with `44dp` circular/squircle icon buttons (Menu, View Toggle, Sort) flanking a pill-shaped (`24dp` radius) search field.
  - Search field displays a subtle 1dp border that transitions smoothly to the Primary Accent on focus, with an animated clear button when text is entered.
  - In **Selection Mode**, the header swaps smoothly via vertical slide + fade into a contextual action bar showing selected count, Rename/Info menu, Move, and Delete.
- **Folder Filter Strip:**
  - Horizontally scrollable pill-shaped chips (`12dp`–`20dp` radius) with subtle hairline borders when unselected and solid Primary Container fill with elevated contrast when selected.
- **Video List Card (Default View):**
  - Full-width rounded card (`16dp` radius) with 1dp hairline border and zero heavy drop shadow.
  - Left: `136dp` wide 16:9 thumbnail (`12dp` radius) featuring a bottom-right translucent dark duration pill (`#B80E1217`) and a slim `3dp` playback progress bar anchored cleanly along the bottom edge of the thumbnail.
  - Right: Two-line video title, compact metadata row with a refined quality/format pill (`4K`, `HLS`, `1080P`), file size, and playback percentage when partially watched.
  - Selection overlay: Primary accent border, tinted surface, and a spring-scaled checkmark badge in the top-right corner of the thumbnail.
- **Video Grid Card (2-Column View):**
  - 2-column symmetric grid card (`16dp` radius) with edge-padded 16:9 thumbnail (`12dp` radius), subtle bottom scrim gradient for the duration pill and slim bottom progress bar, plus clean two-line title and compact format badge underneath.
- **Loading & Empty States:**
  - **Loading:** Shimmering skeleton cards mirroring exact list/grid dimensions instead of a lone spinner.
  - **Empty State:** Calm, structured container with a soft tinted icon badge, concise message, and a single primary CTA button to import videos.

---

## 5. Layout Principles

- **Consistent Rhythm:** `16dp` outer horizontal margins, `12dp` vertical gap between list cards, `12dp` gutters in 2-column grid view.
- **Surface Layering Over Shadows:** Hierarchy is communicated through calibrated background-to-surface contrast and 1dp hairline borders rather than heavy elevation shadows.
- **Thumb-Friendly Ergonomics:** Every interactive icon button maintains at least a `44dp`–`48dp` touch target for comfortable one-handed operation.

---

## 6. Motion & Interaction Philosophy

All motion uses hardware-accelerated transforms (`scale`, `translation`, `alpha`) with Compose spring physics:

- **Tactile Spring Press:** Interactive cards and action buttons compress smoothly (`scale = 0.96f` for cards, `0.90f` for icon buttons) and rebound with `spring(dampingRatio = 0.65f, stiffness = 420f)` plus subtle haptic feedback on long-press selection.
- **View Mode Morph (List ↔ Grid):** `AnimatedContent` with subtle crossfade + slight scale transition (`0.97f -> 1f`) so switching between list and grid feels fluid rather than abrupt.
- **Contextual Header Transition:** Switching between default search header and multi-select toolbar uses `AnimatedContent` with vertical slide + fade (`fadeIn + slideInVertically`).
- **List Reordering & Cascade:** Folder switching and sorting animate item positions via `Modifier.animateItem()` with spring placement specs; initial list reveal uses gentle staggered fade + upward drift.
- **Selection Badge Pop:** Checkmark badges and focus indicators enter with spring `scaleIn` + `fadeIn` and exit crisply.
- **Search Focus & Clear Button:** Search container border color animates smoothly (`animateColorAsState`); the clear icon scales in/out dynamically when text is present.
- **Shimmer Skeleton:** Smooth horizontal light sweep across placeholder shapes during initial scan or import.

---

## 7. Anti-Patterns (Banned)

- No pure black (`#000000`) backgrounds in dark mode.
- No AI blue-purple neon gradients, glowing buttons, or outer neon shadows.
- No emojis used as functional UI icons (use clean Material vector icons in menus and sort lists).
- No excessive decorative animations that block or delay opening a video.
- No heavy drop shadows or cluttered multi-accent palettes.
