package com.app.analytics.dto;

import com.app.statistics.dto.BucketStatisticsResponse;
import com.app.statistics.dto.FileTypeStatisticsResponse;
import com.app.statistics.dto.MetadataStatisticsResponse;
import com.app.statistics.dto.StorageOverviewResponse;
import com.app.statistics.dto.UserStatisticsResponse;

import java.util.List;

public class DashboardResponse {

    private StorageOverviewResponse storageOverview;

    private List<LargestFilesResponse> largestFiles;

    private List<RecentUploadsResponse> recentUploads;

    private List<FileDistributionResponse> fileDistribution;

    private List<BucketAnalyticsResponse> bucketAnalytics;

    private List<StorageGrowthResponse> storageGrowth;

    private List<BucketStatisticsResponse> bucketStatistics;

    private List<UserStatisticsResponse> userStatistics;

    private List<FileTypeStatisticsResponse> fileTypeStatistics;

    private MetadataStatisticsResponse metadataStatistics;

    public DashboardResponse() {
    }

    public StorageOverviewResponse getStorageOverview() {
        return storageOverview;
    }

    public void setStorageOverview(StorageOverviewResponse storageOverview) {
        this.storageOverview = storageOverview;
    }

    public List<LargestFilesResponse> getLargestFiles() {
        return largestFiles;
    }

    public void setLargestFiles(List<LargestFilesResponse> largestFiles) {
        this.largestFiles = largestFiles;
    }

    public List<RecentUploadsResponse> getRecentUploads() {
        return recentUploads;
    }

    public void setRecentUploads(List<RecentUploadsResponse> recentUploads) {
        this.recentUploads = recentUploads;
    }

    public List<FileDistributionResponse> getFileDistribution() {
        return fileDistribution;
    }

    public void setFileDistribution(List<FileDistributionResponse> fileDistribution) {
        this.fileDistribution = fileDistribution;
    }

    public List<BucketAnalyticsResponse> getBucketAnalytics() {
        return bucketAnalytics;
    }

    public void setBucketAnalytics(List<BucketAnalyticsResponse> bucketAnalytics) {
        this.bucketAnalytics = bucketAnalytics;
    }

    public List<StorageGrowthResponse> getStorageGrowth() {
        return storageGrowth;
    }

    public void setStorageGrowth(List<StorageGrowthResponse> storageGrowth) {
        this.storageGrowth = storageGrowth;
    }

    public List<BucketStatisticsResponse> getBucketStatistics() {
        return bucketStatistics;
    }

    public void setBucketStatistics(List<BucketStatisticsResponse> bucketStatistics) {
        this.bucketStatistics = bucketStatistics;
    }

    public List<UserStatisticsResponse> getUserStatistics() {
        return userStatistics;
    }

    public void setUserStatistics(List<UserStatisticsResponse> userStatistics) {
        this.userStatistics = userStatistics;
    }

    public List<FileTypeStatisticsResponse> getFileTypeStatistics() {
        return fileTypeStatistics;
    }

    public void setFileTypeStatistics(List<FileTypeStatisticsResponse> fileTypeStatistics) {
        this.fileTypeStatistics = fileTypeStatistics;
    }

    public MetadataStatisticsResponse getMetadataStatistics() {
        return metadataStatistics;
    }

    public void setMetadataStatistics(MetadataStatisticsResponse metadataStatistics) {
        this.metadataStatistics = metadataStatistics;
    }
}