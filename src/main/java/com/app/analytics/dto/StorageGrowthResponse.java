package com.app.analytics.dto;

public class StorageGrowthResponse {

    private Integer year;

    private Integer month;

    private Long uploadedFiles;

    private Long totalStorage;

    private String readableTotalStorage;

    public StorageGrowthResponse() {
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Long getUploadedFiles() {
        return uploadedFiles;
    }

    public void setUploadedFiles(Long uploadedFiles) {
        this.uploadedFiles = uploadedFiles;
    }

    public Long getTotalStorage() {
        return totalStorage;
    }

    public void setTotalStorage(Long totalStorage) {
        this.totalStorage = totalStorage;
    }

    public String getReadableTotalStorage() {
        return readableTotalStorage;
    }

    public void setReadableTotalStorage(String readableTotalStorage) {
        this.readableTotalStorage = readableTotalStorage;
    }
}