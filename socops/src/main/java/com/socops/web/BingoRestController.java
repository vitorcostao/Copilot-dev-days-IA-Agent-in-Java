package com.socops.web;

import com.socops.data.IcebreakerPrompts;
import com.socops.model.BingoCell;
import com.socops.service.BoardAssembler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/** Serves the game page and the board-generation REST endpoint. */
@Controller
public class BingoRestController {

    @GetMapping("/")
    public String serveLobbyPage() {
        return "game";
    }

    @GetMapping("/api/bingo/fresh-board")
    @ResponseBody
    public List<BingoCell> dispenseFreshBoard() {
        return BoardAssembler.assembleNewBoard();
    }

    @GetMapping("/api/cards/random-question")
    @ResponseBody
    public String serveRandomCardQuestion() {
        var prompts = IcebreakerPrompts.ALL_PROMPTS;
        int index = ThreadLocalRandom.current().nextInt(prompts.size());
        return prompts.get(index);
    }
}
