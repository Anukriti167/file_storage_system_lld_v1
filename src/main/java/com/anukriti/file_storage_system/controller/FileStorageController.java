package com.anukriti.file_storage_system.controller;

import com.anukriti.file_storage_system.service.FileStorageService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/storage")
@AllArgsConstructor
public class FileStorageController {
    private final FileStorageService service;
}
