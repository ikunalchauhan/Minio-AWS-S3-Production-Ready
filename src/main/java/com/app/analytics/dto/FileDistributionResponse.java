package com.app.analytics.dto;

public class FileDistributionResponse {

    private String fileType;

    private Long totalFiles;

    private Long totalStorage;

    private String readableTotalStorage;

    private Double percentage;

    public FileDistributionResponse() {
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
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

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public String getReadableTotalStorage() {
        return readableTotalStorage;
    }

    public void setReadableTotalStorage(String readableTotalStorage) {
        this.readableTotalStorage = readableTotalStorage;
    }
}