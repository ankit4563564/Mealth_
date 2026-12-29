# Mealth — Design System

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Brand Palette & Contrast-Safe Semantic Tokens

Approved brand palette:
- **Soft Lavender:** `#DCCFEB`
- **Deep Plum:** `#49365F`
- **Warm Ivory:** `#F8F5EF`
- **Muted Mauve:** `#9A82AA`

> **Contrast Rule:** Never use Soft Lavender (`#DCCFEB`) or Muted Mauve (`#9A82AA`) for body text on Warm Ivory (`#F8F5EF`). All body text must meet WCAG AA (≥4.5:1) or AAA (≥7:1).

### Light Theme Tokens
| Token | Hex | Usage |
| :--- | :--- | :--- |
| `background` | `#F8F5EF` | Primary Warm Ivory canvas |
| `surface` | `#FFFFFF` | Cards, sheets, elevated containers |
| `surfaceVariant` | `#EFEAF4` | Subtle tinted containers |
| `primary` | `#49365F` | Primary CTA buttons, active states, headings |
| `onPrimary` | `#FFFFFF` | Text/icons on primary |
| `primaryContainer` | `#DCCFEB` | Soft Lavender badges, selected chips |
| `onPrimaryContainer` | `#2D1E3E` | High-contrast text on Soft Lavender |
| `secondary` | `#6E5680` | Darkened Muted Mauve for accessible secondary actions |
| `onBackground` | `#1E1924` | Primary body text (contrast > 13:1 on `#F8F5EF`) |
| `onSurfaceVariant` | `#52495C` | Secondary/caption text (contrast > 7:1) |
| `outline` | `#D4CCE0` | Hairline borders |
| `error` | `#B3261E` | Error states & alerts |
| `success` | `#1E6F50` | Verified / `USER-CONFIRMED` badges |
| `warning` | `#9A5B00` | `NEEDS_REVIEW` / `AI-EXTRACTED` caution badges |

### Dark Theme Tokens
- `background`: `#141118`, `surface`: `#1E1924`, `primary`: `#DCCFEB`, `onPrimary`: `#2D1E3E`, `onBackground`: `#F4EFF8`, `onSurfaceVariant`: `#C7BED2`.

---

## 2. Typography, Spacing, Radii & Components

- **Typography:** `Plus Jakarta Sans` (headings) + `Inter` (body/tables/numbers with `tabular-nums` for lab values).
- **Spacing Scale:** 4 dp base (`4, 8, 12, 16, 24, 32, 48 dp`).
- **Radii:** Cards `16 dp`, Buttons `12 dp`, Chips/Badges `8 dp`, Bottom Sheets `24 dp`.
- **Touch Targets:** Minimum `48 × 48 dp` for all interactive elements.
