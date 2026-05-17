package com.socops.data;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Verifies the icebreaker prompt catalogue used to populate the bingo grid.
 */
class IcebreakerPromptsTests {

    @Test
    @DisplayName("The Tech Life bingo catalogue contains exactly 24 prompts")
    void promptCatalogueContainsTwentyFourPrompts() {
        assertEquals(24, IcebreakerPrompts.ALL_PROMPTS.size(),
                "The board requires exactly 24 non-free prompts for a 5x5 bingo grid.");
    }

    @Test
    @DisplayName("Every prompt entry is non-empty and ready for display")
    void everyPromptIsNotEmpty() {
        for (String prompt : IcebreakerPrompts.ALL_PROMPTS) {
            assertNotNull(prompt, "Prompt entries must not be null");
            assertFalse(prompt.isBlank(), "Prompt entries must not be blank");
        }
    }
}
