package com.example.bai05.controller;

import com.example.bai05.model.entity.Combo;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.util.*;

@Controller
@RequestMapping("/combo")
public class ComboController {

    private static final List<Combo> comboList = new ArrayList<>();

    // hiển thị form
    @GetMapping("/add")
    public String showForm() {
        return "add-combo";
    }

    // xử lý thêm combo
    @PostMapping("/add")
    public String addCombo(
            @RequestParam("name") String name,              // ✅ FIX
            @RequestParam(value = "items", required = false) List<String> items, // ✅ FIX null
            @RequestParam("banner") MultipartFile file,
            RedirectAttributes ra
    ) throws Exception {

        // ❌ validate số món
        if (items == null || items.size() < 2) {
            ra.addFlashAttribute("error", "Phải chọn ít nhất 2 món!");
            return "redirect:/combo/add";
        }

        // ❌ validate file
        if (file.isEmpty()) {
            ra.addFlashAttribute("error", "Chưa chọn banner!");
            return "redirect:/combo/add";
        }

        String uploadDir = "C:/RikkeiFood_Temp/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        // tạo tên unique
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        // lưu file
        file.transferTo(new File(uploadDir + fileName));

        // URL hiển thị
        String imageUrl = "/images/" + fileName;

        Combo combo = new Combo(name, items, imageUrl);
        comboList.add(combo);

        // 👉 IN JSON (có thể bỏ nếu lỗi thư viện)
        ObjectMapper mapper = new ObjectMapper();
        System.out.println(mapper.writeValueAsString(combo));

        ra.addFlashAttribute("combo", combo);

        return "redirect:/combo/result";
    }

    // trang kết quả
    @GetMapping("/result")
    public String result() {
        return "combo-result";
    }
}