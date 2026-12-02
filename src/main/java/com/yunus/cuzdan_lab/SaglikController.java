package com.yunus.cuzdan_lab;

import org.springframework.web.bind.annotation.GetMapping;

public class SaglikController {
    @GetMapping("/saglik")
    public String saglik() {
        return "CuzdanLab calisiyor";
    }
}
