package com.edas.platform;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/exam")
public class ExamController {

    @GetMapping("/health")
    public String health() {
        return "Exam Scheduling Service Running";
    }
}
