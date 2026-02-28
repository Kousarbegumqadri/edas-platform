package com.edas.platform;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/period")
public class PeriodAdjustmentController {

    @PostMapping("/adjust")
    public String adjust() {
        return "Period adjusted successfully";
    }
}
