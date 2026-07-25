package com.app.analytics.service;

import com.app.analytics.dto.*;
import com.app.analytics.repository.StorageAnalyticsRepository;
import com.app.common.util.StorageSizeUtil;
import com.app.statistics.service.StorageStatisticsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StorageAnalyticsServiceImpl implements StorageAnalyticsService {

    private final StorageAnalyticsRepository analyticsRepository;

    private final StorageStatisticsService statisticsService;

    public StorageAnalyticsServiceImpl(StorageAnalyticsRepository analyticsRepository,
            StorageStatisticsService statisticsService) {

        this.analyticsRepository = analyticsRepository;
        this.statisticsService = statisticsService;
    }

    @Override
    public DashboardResponse getDashboard() {

        DashboardResponse dashboard = new DashboardResponse();

        // Storage Overview
        dashboard.setStorageOverview(
                statisticsService.getOverview()
        );

        // Analytics
        dashboard.setLargestFiles(
                getLargestFiles(10)
        );

        dashboard.setRecentUploads(
                getRecentUploads(10)
        );

        dashboard.setFileDistribution(
                getFileDistribution()
        );

        dashboard.setBucketAnalytics(
                getBucketAnalytics()
        );

        dashboard.setStorageGrowth(
                getStorageGrowth()
        );

        // Statistics
        dashboard.setBucketStatistics(
                statisticsService.getBucketStatistics()
        );

        dashboard.setUserStatistics(
                statisticsService.getUserStatistics()
        );

        dashboard.setFileTypeStatistics(
                statisticsService.getFileTypeStatistics()
        );

        dashboard.setMetadataStatistics(
                statisticsService.getMetadataStatistics()
        );

        return dashboard;
    }

    @Override
    public List<LargestFilesResponse> getLargestFiles(int limit) {

        List<LargestFilesResponse> largestFiles =
                analyticsRepository.findLargestFiles(limit);

        largestFiles.forEach(file ->
                file.setReadableFileSize(
                        StorageSizeUtil.format(file.getFileSize())
                )
        );

        return largestFiles;
    }

    @Override
    public List<RecentUploadsResponse> getRecentUploads(int limit) {

        List<RecentUploadsResponse> recentUploads =
                analyticsRepository.findRecentUploads(limit);

        recentUploads.forEach(file ->
                file.setReadableFileSize(
                        StorageSizeUtil.format(file.getFileSize())
                )
        );

        return recentUploads;
    }

    @Override
    public List<FileDistributionResponse> getFileDistribution() {

        List<FileDistributionResponse> distribution =
                analyticsRepository.findFileDistribution();

        long totalFiles = distribution.stream()
                .mapToLong(FileDistributionResponse::getTotalFiles)
                .sum();

        distribution.forEach(item -> {

            item.setReadableTotalStorage(
                    StorageSizeUtil.format(item.getTotalStorage())
            );

            double percentage = totalFiles == 0
                    ? 0.0
                    : (item.getTotalFiles() * 100.0) / totalFiles;

            item.setPercentage(
                    Math.round(percentage * 100.0) / 100.0
            );

        });

        return distribution;
    }


    @Override
    public List<BucketAnalyticsResponse> getBucketAnalytics() {

        List<BucketAnalyticsResponse> bucketAnalytics =
                analyticsRepository.findBucketAnalytics();

        bucketAnalytics.forEach(bucket -> {

            bucket.setReadableTotalStorage(
                    StorageSizeUtil.format(bucket.getTotalStorage())
            );

            bucket.setReadableAverageFileSize(
                    StorageSizeUtil.format(bucket.getAverageFileSize().longValue())
            );

        });

        return bucketAnalytics;
    }

    @Override
    public List<StorageGrowthResponse> getStorageGrowth() {

        List<StorageGrowthResponse> storageGrowth =
                analyticsRepository.findStorageGrowth();

        storageGrowth.forEach(item ->
                item.setReadableTotalStorage(
                        StorageSizeUtil.format(item.getTotalStorage())
                )
        );

        return storageGrowth;
    }
}