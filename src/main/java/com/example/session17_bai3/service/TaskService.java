package com.example.session17_bai3.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TaskService {

    public boolean isTaskOwner(UUID taskId,
                               String username) {

        return true;
    }

    public String getTaskCreator(UUID taskId) {

        return "developer1";
    }
}