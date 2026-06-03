package com.example.session17_bai3.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProjectManagementController {

    @PostMapping("/projects")
    @PreAuthorize("hasRole('PO')")
    public String createProject() {

        return "Tạo dự án thành công";
    }

    @PutMapping("/sprints/{id}")
    @PreAuthorize("hasRole('SM')")
    public String manageSprint(
            @PathVariable UUID id) {

        return "Quản lý sprint " + id;
    }

    @PutMapping("/tasks/{taskId}/status")
    @PreAuthorize(
            "(hasRole('DEV') or hasRole('QA')) "
                    + "and "
                    + "@taskService.isTaskOwner(#taskId, authentication.name)"
    )
    public String updateTaskStatus(
            @PathVariable UUID taskId) {

        return "Cập nhật task " + taskId;
    }

    @DeleteMapping("/tasks/{taskId}")
    @PreAuthorize(
            "hasRole('PO') "
                    + "or "
                    + "@taskService.isTaskOwner(#taskId, authentication.name)"
    )
    public String deleteTask(
            @PathVariable UUID taskId) {

        return "Xóa task " + taskId;
    }
}