package com.app.statistics.controller;

import com.app.statistics.dto.BucketStatisticsResponse;
import com.app.statistics.dto.FileTypeStatisticsResponse;
import com.app.statistics.dto.MetadataStatisticsResponse;
import com.app.statistics.dto.StorageOverviewResponse;
import com.app.statistics.dto.UserStatisticsResponse;
import com.app.statistics.service.StorageStatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/statistics")
@Tag(name = "Storage Statistics", description = "APIs for retrieving storage statistics and usage metrics.")
public class StorageStatisticsController {

    private final StorageStatisticsService statisticsService;

    public StorageStatisticsController(StorageStatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @Operation(
            summary = "Get storage overview",
            description = "Returns an overview of storage usage including total files, buckets and storage size."
    )
    @GetMapping("/overview")
    public StorageOverviewResponse getOverview() {
        return statisticsService.getOverview();
    }

    @Operation(summary = "Get bucket statistics", description = "Returns storage statistics grouped by bucket.")
    @GetMapping("/buckets")
    public List<BucketStatisticsResponse> getBucketStatistics() {
        return statisticsService.getBucketStatistics();
    }

    @Operation(summary = "Get user statistics", description = "Returns storage statistics grouped by uploader.")
    @GetMapping("/users")
    public List<UserStatisticsResponse> getUserStatistics() {
        return statisticsService.getUserStatistics();
    }

    @Operation(summary = "Get file type statistics",
            description = "Returns storage statistics grouped by file type.")
    @GetMapping("/file-types")
    public List<FileTypeStatisticsResponse> getFileTypeStatistics() {
        return statisticsService.getFileTypeStatistics();
    }

    @Operation(summary = "Get metadata statistics",
            description = "Returns aggregated metadata statistics for stored files.")
    @GetMapping("/metadata")
    public MetadataStatisticsResponse getMetadataStatistics() {
        return statisticsService.getMetadataStatistics();
    }

}