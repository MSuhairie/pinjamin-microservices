package com.pinjamin.loan_service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

// Endpoint REST untuk laporan
@RestController
@RequestMapping("/reports")
public class ReportController {
    private final ReportService service;

    // Menerima service lewat constructor injection
    public ReportController(ReportService service) {
        this.service = service;
    }

    // GET /reports/overdue untuk melihat laporan tunggakan
    @GetMapping("/overdue")
    public List<OverdueGroup> overdue(@RequestParam(defaultValue = "1") int minDays) {
        return service.overdue(minDays);
    }
}
