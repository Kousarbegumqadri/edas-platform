package com.edas.platform;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/allocation")
public class AllocationController {

    @PostMapping("/{examId}")
    public String allocate(@PathVariable String examId) {
        return "Allocation completed for exam " + examId;
    }
}
