# Design System Specification: High-End Editorial Android Experience

## 1. Overview & Creative North Star
### The Creative North Star: "The Digital Curator"
This design system rejects the "utilitarian grid" common in mobile utilities. Instead, it adopts the persona of a **High-End Digital Curator**. It treats every note as a piece of curated content, utilizing expansive white space, intentional asymmetry, and a sophisticated typographic scale to reduce cognitive load. 

The goal is to move beyond the "template" look. We achieve this by breaking the rigid verticality of standard Android apps, using overlapping surfaces and "Ghost Borders" to create a UI that feels fluid, organic, and premium.

---

## 2. Colors & Surface Philosophy
The palette is rooted in high-contrast neutrals with a "Electric Blue" primary accent that demands attention without overwhelming the content.

### The "No-Line" Rule
**Explicit Instruction:** Designers are prohibited from using 1px solid borders to define sections. Layout boundaries must be established exclusively through:
1.  **Background Color Shifts:** Placing a `surface-container-low` component on a `surface` background.
2.  **Vertical Space:** Utilizing the Spacing Scale to create "breathing zones" that naturally group content.

### Surface Hierarchy & Nesting
Treat the UI as a physical stack of fine paper or frosted glass. Depth is achieved by "nesting" tokens:
*   **Base Layer:** `surface` (controlled by color_mode)
*   **Secondary Sectioning:** `surface-container-low` (controlled by color_mode)
*   **Primary Interactive Cards:** `surface-container-lowest` (controlled by color_mode) for maximum lift.
*   **Sunken Elements:** `surface-dim` (controlled by color_mode) for non-interactive or backgrounded metadata.

### The "Glass & Gradient" Rule
To elevate the "Pro" feel, use **Glassmorphism** for floating elements (like FABs or Navigation Bars). Apply a semi-transparent `surface` color with a 16px-24px backdrop blur.
*   **Signature Textures:** For primary CTAs, use a subtle linear gradient from `primary` (#0037aa) to `primary-container` (#004adf) at a 135-degree angle to add a "liquid" depth that flat colors lack.

---

## 3. Typography
We utilize a dual-font strategy to balance editorial authority with functional readability.

| Level | Font | Token | Weight | Size | Use Case |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Display** | Manrope | `display-lg` | 700 | 3.5rem | Hero note titles, empty states |
| **Headline**| Manrope | `headline-md`| 600 | 1.75rem| Section headers, folder names |
| **Title**   | Inter   | `title-lg`   | 500 | 1.375rem| Note cards, modal titles |
| **Body**    | Inter   | `body-lg`    | 400 | 1.0rem  | Main note content |
| **Label**   | Inter   | `label-md`   | 600 | 0.75rem | Metadata, timestamps, tags |

**Editorial Intent:** Use `display-lg` with generous negative letter-spacing (-0.02em) to create a bold, authoritative "magazine" feel. Pair it with `body-lg` set at a line-height of 1.6 for maximum legibility during long-form writing.

---

## 4. Elevation & Depth
### The Layering Principle
Avoid the "Material 2" shadow-heavy look. Instead, achieve depth through Tonal Layering.
*   **Ambient Shadows:** If an element must float (e.g., a Bottom Sheet), use a shadow with a blur of 32dp and an opacity of 4% using the `on-surface` color. It should feel like a soft glow, not a dark drop-shadow.
*   **The "Ghost Border" Fallback:** If accessibility requires a container definition, use the `outline-variant` token (#c5c5d4) at **15% opacity**. This creates a "suggestion" of a boundary rather than a hard wall.

---

## 5. Components

### Cards & Lists
*   **Rule:** Forbid the use of divider lines. 
*   **Implementation:** Use a 1.4rem (`spacing-4`) vertical gap between items. Group items by placing them inside a `surface-container-low` wrapper with an `md` (0.75rem) corner radius.
*   **Interaction:** On press, the card should transition from `surface-container-lowest` to `surface-container-high` rather than showing a grey ripple.

### Buttons
*   **Primary:** Gradient fill (`primary` to `primary-container`), `full` roundedness, and `on-primary` text.
*   **Secondary:** No background. Use a `title-sm` font weight with the `primary` color and a subtle `surface-container-highest` hover state.
*   **Icon Buttons:** Use a 48x48dp touch target, but the icon itself should be 24dp. Background should be `surface-variant` at 20% opacity.

### Input Fields (The Writing Canvas)
*   **Styling:** No "box" or "underline." The writing area is an edge-to-edge canvas.
*   **Focus State:** The cursor and selection handles use `surface-tint`. The background remains clean to minimize distraction.

### Additional Contextual Components
*   **The Floating Toolbar:** A glassmorphic pill docked at the bottom of the editor containing formatting tools. Uses `surface-container-lowest` at 80% opacity with a `lg` (1rem) corner radius.
*   **Note Tags:** `secondary-container` background with `on-secondary-container` text. Use `sm` (0.25rem) roundedness for a sharper, pro look.

---

## 6. Do’s and Don’ts

### Do
*   **Do** use asymmetrical margins (e.g., a wider left margin for titles) to create an editorial rhythm.
*   **Do** leverage `surface-container-highest` for inactive UI elements like "Archived" notes to visually push them into the background.
*   **Do** use the `primary-fixed-dim` token for subtle accents in Dark Mode to maintain "vibrancy without glare."

### Don't
*   **Don't** use 100% black (#000000). Use `inverse-surface` (#313030) for deep tones to keep the palette sophisticated.
*   **Don't** use standard Android "Ripple" effects that cover the whole component. Use a soft "center-out" fade to maintain the premium feel.
*   **Don't** crowd the screen. If a screen has more than 5 primary actions, move them into a "more" menu to preserve white space.