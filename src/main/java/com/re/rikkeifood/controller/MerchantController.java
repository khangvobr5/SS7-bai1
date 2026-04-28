package com.re.rikkeifood.controller;

import com.re.rikkeifood.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MerchantController {

    // Hiển thị form
    @GetMapping("/merchant/profile")
    public String showForm(Model model) {
        model.addAttribute("profile", new RestaurantProfile());
        return "profile";
    }

    // Xử lý submit
    @PostMapping("/merchant/update-profile")
    public String updateProfile(RestaurantProfile profile) {

        System.out.println("Tên quán: " + profile.getName());
        System.out.println("SĐT: " + profile.getPhone());
        System.out.println("Active: " + profile.isActive());

        return "success";
    }
}