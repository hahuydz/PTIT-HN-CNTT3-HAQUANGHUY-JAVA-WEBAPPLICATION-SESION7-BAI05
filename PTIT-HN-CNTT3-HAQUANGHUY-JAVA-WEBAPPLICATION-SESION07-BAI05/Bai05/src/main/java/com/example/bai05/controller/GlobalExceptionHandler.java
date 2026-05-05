package com.example.bai05.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleFileSize(IllegalStateException ex, Model model) {

        if (ex.getMessage().contains("exceeds maximum size")) {
            model.addAttribute("error", "File quá lớn (>10MB)!");
        } else {
            model.addAttribute("error", "Lỗi hệ thống!");
        }

        return "error";
    }
}