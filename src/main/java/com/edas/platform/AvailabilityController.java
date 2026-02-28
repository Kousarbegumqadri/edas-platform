package com.edas.platform;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {

    @GetMapping("/health")
    public String health() {
        return "Employee Availability Service Running";
    }
}
