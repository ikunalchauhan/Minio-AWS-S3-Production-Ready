package com.app.analytics.controller;

import com.app.analytics.dto.BucketAnalyticsResponse;
import com.app.analytics.dto.DashboardResponse;
import com.app.analytics.dto.FileDistributionResponse;
import com.app.analytics.dto.LargestFilesResponse;
import com.app.analytics.dto.RecentUploadsResponse;
import com.app.analytics.dto.StorageGrowthResponse;
import com.app.analytics.service.StorageAnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@Validated
@Tag(
        name = "Storage Analytics",
        description = "Analytics APIs for enterprise storage dashboard"
)
public class StorageAnalyticsController {

    private final StorageAnalyticsService analyticsService;

    public StorageAnalyticsController(StorageAnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @Operation(summary = "Get complete analytics dashboard")
    @GetMapping("/dashboard")
    public DashboardResponse getDashboard() {
        return analyticsService.getDashboard();
    }

    @Operation(summary = "Get largest stored files")
    @GetMapping("/largest-files")
    public List<LargestFilesResponse> getLargestFiles(
            @Parameter(description = "Maximum number of files to return")
            @RequestParam(defaultValue = "10")
            @Min(1)
            @Max(100)
            int limit
    ) {

        return analyticsService.getLargestFiles(limit);
    }

    @Operation(summary = "Get recent uploaded files")
    @GetMapping("/recent-uploads")
    public List<RecentUploadsResponse> getRecentUploads(

            @Parameter(description = "Maximum number of files to return")
            @RequestParam(defaultValue = "10")
            @Min(1)
            @Max(100)
            int limit
    ) {

        return analyticsService.getRecentUploads(limit);
    }

    @Operation(summary = "Get file type distribution")
    @GetMapping("/file-distribution")
    public List<FileDistributionResponse> getFileDistribution() {

        return analyticsService.getFileDistribution();
    }

    @Operation(summary = "Get bucket analytics")
    @GetMapping("/bucket-analytics")
    public List<BucketAnalyticsResponse> getBucketAnalytics() {

        return analyticsService.getBucketAnalytics();
    }

    @Operation(summary = "Get monthly storage growth")
    @GetMapping("/storage-growth")
    public List<StorageGrowthResponse> getStorageGrowth() {

        return analyticsService.getStorageGrowth();
    }

}