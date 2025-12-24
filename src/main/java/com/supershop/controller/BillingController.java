package com.supershop.controller;

import com.supershop.dto.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    @PostMapping("/invoice")
    public ResponseEntity<ApiResponse> createInvoice() {
        return ResponseEntity.ok(new ApiResponse(true, "invoice-created (stub)"));
    }
}
