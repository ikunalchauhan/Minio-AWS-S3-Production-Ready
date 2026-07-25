package com.app.lifecycle.controller;

import com.app.lifecycle.dto.LifecycleResponse;
import com.app.lifecycle.service.LifecycleService;
import com.app.storage.entity.FileMetadata;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lifecycle")
@Tag(name = "File Lifecycle Management", description = "APIs for managing the lifecycle of stored files.")
public class LifecycleController {

    private final LifecycleService lifecycleService;

    public LifecycleController(LifecycleService lifecycleService) {
        this.lifecycleService = lifecycleService;
    }

    @Operation(summary = "Archive a file",
                description = "Moves a file from ACTIVE to ARCHIVED status.")
    @PutMapping("/archive/{id}")
    public LifecycleResponse archive(@PathVariable
                                         @Parameter(description = "Unique metadata identifier") String id) {
        return lifecycleService.archive(id);
    }

    @Operation(summary = "Restore a file",
            description = "Restores an archived or soft deleted file back to ACTIVE status.")
    @PutMapping("/restore/{id}")
    public LifecycleResponse restore(@PathVariable
                                         @Parameter(description = "Unique metadata identifier") String id) {
        return lifecycleService.restore(id);
    }

    @Operation(summary = "Soft delete a file",
                description = "Marks a file as DELETED without permanently removing it.")
    @PutMapping("/soft-delete/{id}")
    public LifecycleResponse softDelete(@PathVariable
                                            @Parameter(description = "Unique metadata identifier") String id) {
        return lifecycleService.softDelete(id);
    }

    @Operation(summary = "Permanently delete a file",
            description = "Permanently removes a file and its metadata from the storage system.")
    @DeleteMapping("/permanent-delete/{id}")
    public LifecycleResponse permanentDelete(@PathVariable
                                                 @Parameter(description = "Unique metadata identifier") String id) {
        return lifecycleService.permanentDelete(id);
    }

    @Operation(summary = "Get active files",
                description = "Returns paginated metadata for all active files.")
    @GetMapping("/active")
    public Page<FileMetadata> active(
            @RequestParam(defaultValue = "0")
                @Parameter(description = "Page number") int page,

            @RequestParam(defaultValue = "10")
                @Parameter(description = "Number of records per page") int size) {

        return lifecycleService.getActiveFiles(page, size);
    }

    @Operation(summary = "Get archived files",
                description = "Returns paginated metadata for all archived files.")
    @GetMapping("/archived")
    public Page<FileMetadata> archived(
            @RequestParam(defaultValue = "0") @Parameter(description = "Page number") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Number of records per page") int size) {

        return lifecycleService.getArchivedFiles(page, size);
    }

    @Operation(summary = "Get deleted files",
                description = "Returns paginated metadata for all soft deleted files.")
    @GetMapping("/deleted")
    public Page<FileMetadata> deleted(
            @RequestParam(defaultValue = "0") @Parameter(description = "Page number") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Number of records per page") int size) {

        return lifecycleService.getDeletedFiles(page, size);
    }
}