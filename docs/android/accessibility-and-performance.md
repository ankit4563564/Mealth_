# Mealth — Accessibility and Performance Plan

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Accessibility Requirements

- **TalkBack / Screen Readers:** Meaningful `contentDescription` on all icons, charts, and document thumbnails; logical focus order.
- **Dynamic Text Scaling:** Support up to `200%` font scale without clipping or overlapping text.
- **Touch Targets:** Minimum `48 dp × 48 dp` on all buttons, chips, and list actions.
- **Readable Medical Charts:** High-contrast lines + data-point markers + tabular fallback view for screen readers.
- **Reduced Motion:** Respect `Settings.Global.ANIMATOR_DURATION_SCALE` and `prefers-reduced-motion` equivalents.

---

## 2. Performance Engineering & Measurement Plan

- **Main-Thread Discipline:** Zero disk/network/JSON parsing on main thread; use `Dispatchers.IO` and `Dispatchers.Default`.
- **Compose Stability:** Use `@Immutable` / `@Stable` UI models, `key` in `LazyColumn`, and `derivedStateOf` for scroll/filter state.
- **Image & PDF Optimisation:** Downsample thumbnails via Coil; render PDF pages lazily on background threads.
- **Search Cancellation:** `debounce(300ms)` + `flatMapLatest` to cancel stale searches.

### Measurement Plan (Targets vs. Measured Baselines)
> **Rule:** Do not claim smoothness without physical-device measurements. Baselines will be recorded in M1/M3 using Android Macrobenchmark + Perfetto on representative mid-range Android devices (e.g., 4–6 GB RAM, Android 12–15).

| Metric | Target | Baseline (M0) |
| :--- | :--- | :--- |
| Cold Startup (TTID) | < 1,200 ms | Not yet measured (M1) |
| Jank / Frozen Frames | < 1% janky, 0% frozen | Not yet measured (M1) |
| Crash-Free Sessions | ≥ 99.5% | Not yet measured (M1) |
| ANR Rate | < 0.1% | Not yet measured (M1) |
