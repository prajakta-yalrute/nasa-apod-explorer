package com.apod.explorer.controller;

import com.apod.explorer.model.Apod;
import com.apod.explorer.service.ApodService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApodController {

    private final ApodService apodService;

    public ApodController(ApodService apodService) {
        this.apodService = apodService;
    }

    @GetMapping("/today")
    public ResponseEntity<Apod> today() {
        return ResponseEntity.ok(apodService.getToday());
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<Apod> byDate(@PathVariable String date) {
        return ResponseEntity.ok(apodService.getByDate(date));
    }

    @GetMapping("/range")
    public ResponseEntity<Apod[]> range(@RequestParam String start, @RequestParam String end) {
        return ResponseEntity.ok(apodService.getRange(start, end));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("ok");
    }
}
