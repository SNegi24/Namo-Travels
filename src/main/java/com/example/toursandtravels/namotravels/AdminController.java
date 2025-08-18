package com.example.toursandtravels.namotravels;

import com.example.toursandtravels.namotravels.Entity.PackageEntity;
import com.example.toursandtravels.namotravels.Repo.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private PackageRepository packageRepository;

    @GetMapping("/login")
    public String showAdminLogin() {
        return "admin-login";
    }

    @GetMapping("/dashboard")
    public String showAdminDashboard(Model model) {
        model.addAttribute("packages", packageRepository.findAll());
        model.addAttribute("newPackage", new PackageEntity());
        return "admin-dashboard";
    }

    @PostMapping("/packages/add")
    public String addPackage(@ModelAttribute("newPackage") PackageEntity newPackage) {
        packageRepository.save(newPackage);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/packages/edit/{id}")
    public String showEditPackageForm(@PathVariable("id") Long id, Model model) {
        PackageEntity packageEntity = packageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid package Id:" + id));
        model.addAttribute("package", packageEntity);
        return "admin-edit-package";
    }

    @PostMapping("/packages/update/{id}")
    public String updatePackage(@PathVariable("id") Long id, @ModelAttribute("package") PackageEntity packageDetails) {
        PackageEntity packageEntity = packageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid package Id:" + id));

        packageEntity.setName(packageDetails.getName());
        packageEntity.setDescription(packageDetails.getDescription());
        packageEntity.setPrice(packageDetails.getPrice());
        packageEntity.setImageUrl(packageDetails.getImageUrl());
        packageEntity.setCategory(packageDetails.getCategory());
        // 'destination' and 'duration' were removed as they are not in your final entity

        packageRepository.save(packageEntity);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/packages/delete/{id}")
    public String deletePackage(@PathVariable("id") Long id) {
        packageRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }
}