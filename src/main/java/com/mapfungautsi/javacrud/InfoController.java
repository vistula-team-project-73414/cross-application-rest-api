package com.mapfungautsi.javacrud;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class InfoController {

    @GetMapping("/api/info")
    public Map<String, String> getInfo() {

        return Map.of(
                "studentId", "73414",
                "applicationName", "Java CRUD REST",
                "version", "1.0"
        );
    }
}