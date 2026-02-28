package com.edas.platform;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class EdasController {

    @GetMapping("/health")
    public String health() {
        return "EDAS Platform is Running";
    }

    @PostMapping("/allocate/{examId}")
    public String allocate(@PathVariable String examId) {
        return "Duty allocated for exam " + examId;
    }

    @PostMapping("/adjust")
    public String adjustPeriod() {
        return "Period adjusted successfully";
    }
}
