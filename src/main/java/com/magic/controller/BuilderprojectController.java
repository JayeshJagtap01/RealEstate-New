package com.magic.controller;
 
import com.magic.domain.Builderproject;
import com.magic.domain.Property.Status;

import java.util.List;
import java.util.ArrayList;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import com.magic.service.BuilderprojectService;


@Controller
@RequestMapping("/builder")
public class BuilderprojectController {
 
    @Autowired
    private  BuilderprojectService builderService;

    @PostMapping("/save-project")
    public String saveBuilder(@ModelAttribute("builder") Builderproject builder) {

        try {

            List<String> imageList = new ArrayList<>();

            // ✅ IMAGE → BASE64
            if (builder.getProjectImageFiles() != null) {
                for (MultipartFile file : builder.getProjectImageFiles()) {

                    if (!file.isEmpty()) {

                        String base64 = Base64.getEncoder()
                                .encodeToString(file.getBytes());

                        imageList.add(base64);
                    }
                }
            }

            // ✅ Save in DB
            builder.setProjectImages(String.join(",", imageList));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🔥 Finally save project
        builderService.saveProject(builder);

        return "redirect:/";
    }
    

    @PostMapping("/admin/builder/approve/{id}")
    public String approveBuilder(@PathVariable Long id) {
        builderService.updateApprovalStatus(id, Builderproject.Status.APPROVED);
        return "redirect:/admin/builder_projects";
    }


    @PostMapping("/admin/builder/reject/{id}")
    public String rejectBuilder(@PathVariable Long id) {
        builderService.updateApprovalStatus(id, Builderproject.Status.REJECTED);
        return "redirect:/admin/builder_projects";
    }
}