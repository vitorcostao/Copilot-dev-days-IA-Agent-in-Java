# Copilot Instructions

This repository uses a simple HTML/CSS frontend for a Spring Boot social bingo game. The primary goal is to keep designs polished, maintainable, and aligned with the current corporate glass aesthetic.

## Design Guide

- **Theme:** Corporate Clean Blue with Gradient Glass UI and Metallic Chrome accents.
- **Palette:** Use deep navy/indigo bases, crisp blue highlights, soft white/ice accents, and chrome-inspired border gradients.
- **Surfaces:** Prefer translucent glass panels with blurred backdrops and subtle inner glow.
- **Typography:** Use a refined modern sans-serif stack and avoid generic or overly common UI fonts.
- **Hierarchy:** Keep headings strong and purposeful, use descriptive subheadings, and keep copy concise.
- **Interaction:** Add motion only where it supports clarity and polish. Use subtle transitions, hover lift, and focused entrance/overlay animations.
- **Responsiveness:** Ensure all content scales on narrow screens and short viewports. Add vertical scrolling for overflowing page content and keep horizontal overflow hidden.
- **Accessibility:** Preserve button labels, focus states, and semantic structure. Keep text contrast comfortable on dark/glass backgrounds.
- **Consistency:** Implement shared theme variables and reusable classes in `socops/src/main/resources/static/css/app.css`.

## Frontend Guidance

- Use the existing `game.html` template for layout changes.
- Keep the JavaScript game logic unchanged unless a visual improvement requires a small markup adaptation.
- Avoid introducing external dependencies or third-party UI libraries.
- Prefer CSS-only enhancements for polish and maintain performance.

## Update Notes

When the design or layout is changed significantly, update this file with any new theme rules, new utility classes, or updated responsive behavior.
