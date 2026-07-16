package com.code.task.controller;

import com.code.task.service.RaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RaceController {
    @Autowired
    private RaceService raceService;

    @GetMapping("/occurs")
    public void occursRace() throws InterruptedException {
        raceService.occursRace();
    }

}
