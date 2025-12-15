package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/game")
@CrossOrigin("*")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @PostMapping("/start")
    public String start(@RequestParam String name) {
        service.startGame(name);
        return "Game started for " + name;
    }

    @GetMapping("/play")
    public GameResponse play() {
        return service.play();
    }

    @PostMapping("/solve")
    public GameResponse solve(@RequestParam String answer) {
        return service.solvePuzzle(answer);
    }
}
