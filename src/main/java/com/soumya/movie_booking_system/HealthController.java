package com.soumya.movie_booking_system;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HealthController {
        @GetMapping("/health")
        public String health() {
            return "Service is up!";
        }
    }

