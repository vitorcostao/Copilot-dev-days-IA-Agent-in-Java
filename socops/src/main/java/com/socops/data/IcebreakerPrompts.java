package com.socops.data;

import java.util.List;

/**
 * Central catalogue of every icebreaker prompt that can appear on a board.
 * Exactly 24 entries — one fewer than the 25-cell grid, because the
 * centre cell is always the free space.
 */
public final class IcebreakerPrompts {

    public static final String FREE_CELL_LABEL = "FREE SPACE";

    public static final List<String> ALL_PROMPTS = List.of(
            "starts every sprint planning with a product-market-fit joke",
            "keeps a secret startup idea documented in a prototype repo",
            "uses dark mode in their IDE and a neon desktop wallpaper",
            "has renamed a branch to a movie quote on purpose",
            "writes commit messages like a launch headline",
            "answers Slack threads with emojis, GIFs, or memes",
            "prefers keyboard shortcuts so much they avoid the mouse",
            "keeps a post-it chaos map of bugs and feature requests",
            "demoed a feature that only worked after a restart",
            "has a sticker-covered laptop from hackathons and meetups",
            "uses a standing desk setup for late-night coding sessions",
            "believes the best MVP is sometimes a whiteboard sketch",
            "has a favorite VS Code extension they recommend to everyone",
            "runs production dashboards like a video game HUD",
            "debugs faster after a coffee stand-up or a walk",
            "has ever accidentally pushed directly to main during a demo",
            "keeps a list of crazy feature ideas in a notes app",
            "prefers pair programming when the bug gets weird",
            "has a ritual for backing up their laptop before deploy",
            "calls the team a ‘tribe’, ‘pod’ or ‘crew’ in stand-ups",
            "keeps a secret set of terminal aliases for chaotic builds",
            "likes building minimum lovable products over perfect code",
            "has told the story of ‘the one time the deploy worked’",
            "uses a hidden Kanban board on sticky notes for side projects"
    );

    private IcebreakerPrompts() {
        /* catalogue only — no instances */
    }
}
