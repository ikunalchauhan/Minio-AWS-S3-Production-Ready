package com.app.analytics.dto;

public class BucketAnalyticsResponse {

    private String bucketName;

    private Long totalFiles;

    private Long totalStorage;

    private String readableTotalStorage;

    private Double averageFileSize;

    private String readableAverageFileSize;

    public BucketAnalyticsResponse() {
    }

    public String getBucketName() {
        return bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public Long getTotalFiles() {
        return totalFiles;
    }

    public void setTotalFiles(Long totalFiles) {
        this.totalFiles = totalFiles;
    }

    public Long getTotalStorage() {
        return totalStorage;
    }

    public void setTotalStorage(Long totalStorage) {
        this.totalStorage = totalStorage;
    }

    public Double getAverageFileSize() {
        return averageFileSize;
    }

    public void setAverageFileSize(Double averageFileSize) {
        this.averageFileSize = averageFileSize;
    }

    public String getReadableTotalStorage() {
        return readableTotalStorage;
    }

    public void setReadableTotalStorage(String readableTotalStorage) {
        this.readableTotalStorage = readableTotalStorage;
    }

    public String getReadableAverageFileSize() {
        return readableAverageFileSize;
    }

    public void setReadableAverageFileSize(String readableAverageFileSize) {
        this.readableAverageFileSize = readableAverageFileSize;
    }
}