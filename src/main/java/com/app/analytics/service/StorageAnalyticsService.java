package com.app.analytics.service;

import com.app.analytics.dto.BucketAnalyticsResponse;
import com.app.analytics.dto.DashboardResponse;
import com.app.analytics.dto.FileDistributionResponse;
import com.app.analytics.dto.LargestFilesResponse;
import com.app.analytics.dto.RecentUploadsResponse;
import com.app.analytics.dto.StorageGrowthResponse;

import java.util.List;

public interface StorageAnalyticsService {

    DashboardResponse getDashboard();

    List<LargestFilesResponse> getLargestFiles(int limit);

    List<RecentUploadsResponse> getRecentUploads(int limit);

    List<FileDistributionResponse> getFileDistribution();

    List<BucketAnalyticsResponse> getBucketAnalytics();

    List<StorageGrowthResponse> getStorageGrowth();

}