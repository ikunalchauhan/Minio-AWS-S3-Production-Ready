package com.app.analytics.dto;

import java.time.Instant;

public class FileSummaryResponse {

    private String id;

    private String originalName;

    private String bucketName;

    private Long fileSize;

    private String fileType;

    private String readableFileSize;

    private String uploadedBy;

    private Instant uploadedAt;

    public FileSummaryResponse() {
    }

    public FileSummaryResponse(String id,
                               String originalName,
                               String bucketName,
                               Long fileSize,
                               String fileType,
                               String readableFileSize,
                               String uploadedBy,
                               Instant uploadedAt) {

        this.id = id;
        this.originalName = originalName;
        this.bucketName = bucketName;
        this.fileSize = fileSize;
        this.fileType = fileType;
        this.readableFileSize = readableFileSize;
        this.uploadedBy = uploadedBy;
        this.uploadedAt = uploadedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getBucketName() {
        return bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public Instant getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(Instant uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public String getReadableFileSize() {
        return readableFileSize;
    }

    public void setReadableFileSize(String readableFileSize) {
        this.readableFileSize = readableFileSize;
    }
}