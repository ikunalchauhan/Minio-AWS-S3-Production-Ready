package com.app.analytics.repository;

import com.app.analytics.dto.BucketAnalyticsResponse;
import com.app.analytics.dto.FileDistributionResponse;
import com.app.analytics.dto.LargestFilesResponse;
import com.app.analytics.dto.RecentUploadsResponse;
import com.app.analytics.dto.StorageGrowthResponse;

import java.util.List;

public interface StorageAnalyticsRepository {

    /**
     * Returns the largest files ordered by size.
     */
    List<LargestFilesResponse> findLargestFiles(int limit);

    /**
     * Returns the latest uploaded files.
     */
    List<RecentUploadsResponse> findRecentUploads(int limit);

    /**
     * Returns distribution of files by type.
     */
    List<FileDistributionResponse> findFileDistribution();

    /**
     * Returns analytics for every bucket.
     */
    List<BucketAnalyticsResponse> findBucketAnalytics();

    /**
     * Returns storage growth grouped by month.
     */
    List<StorageGrowthResponse> findStorageGrowth();

}