package com.app.analytics.repository;

import com.app.analytics.dto.*;
import com.app.storage.entity.FileMetadata;
import com.app.storage.entity.FileStatus;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.core.aggregation.DateOperators;
import java.util.List;

@Repository
public class StorageAnalyticsRepositoryImpl implements StorageAnalyticsRepository {

    private final MongoTemplate mongoTemplate;

    public StorageAnalyticsRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public List<LargestFilesResponse> findLargestFiles(int limit) {

        Aggregation aggregation = Aggregation.newAggregation(

                Aggregation.match(
                        Criteria.where("status").is(FileStatus.ACTIVE)
                ),

                Aggregation.sort(
                        Sort.Direction.DESC,
                        "fileSize"
                ),

                Aggregation.limit(limit),

                Aggregation.project(
                        "id",
                        "originalName",
                        "bucketName",
                        "fileSize",
                        "fileType",
                        "uploadedBy",
                        "uploadedAt"
                )

        );

        AggregationResults<LargestFilesResponse> results =
                mongoTemplate.aggregate(
                        aggregation,
                        FileMetadata.class,
                        LargestFilesResponse.class
                );

        return results.getMappedResults();
    }

    @Override
    public List<RecentUploadsResponse> findRecentUploads(int limit) {

        Aggregation aggregation = Aggregation.newAggregation(

                Aggregation.match(
                        Criteria.where("status").is(FileStatus.ACTIVE)
                ),

                Aggregation.sort(
                        Sort.Direction.DESC,
                        "uploadedAt"
                ),

                Aggregation.limit(limit),

                Aggregation.project(
                        "id",
                        "originalName",
                        "bucketName",
                        "fileSize",
                        "fileType",
                        "uploadedBy",
                        "uploadedAt"
                )

        );

        AggregationResults<RecentUploadsResponse> results =
                mongoTemplate.aggregate(
                        aggregation,
                        FileMetadata.class,
                        RecentUploadsResponse.class
                );

        return results.getMappedResults();
    }

    @Override
    public List<FileDistributionResponse> findFileDistribution() {

        Aggregation aggregation = Aggregation.newAggregation(

                Aggregation.match(
                        Criteria.where("status").is(FileStatus.ACTIVE)
                ),

                Aggregation.group("fileType")
                        .count().as("totalFiles")
                        .sum("fileSize").as("totalStorage"),

                Aggregation.project()
                        .and("_id").as("fileType")
                        .and("totalFiles").as("totalFiles")
                        .and("totalStorage").as("totalStorage"),

                Aggregation.sort(
                        Sort.Direction.DESC,
                        "totalFiles"
                )

        );

        AggregationResults<FileDistributionResponse> results =
                mongoTemplate.aggregate(
                        aggregation,
                        FileMetadata.class,
                        FileDistributionResponse.class
                );

        return results.getMappedResults();
    }

    @Override
    public List<BucketAnalyticsResponse> findBucketAnalytics() {

        Aggregation aggregation = Aggregation.newAggregation(

                Aggregation.match(
                        Criteria.where("status").is(FileStatus.ACTIVE)
                ),

                Aggregation.group("bucketName")
                        .count().as("totalFiles")
                        .sum("fileSize").as("totalStorage")
                        .avg("fileSize").as("averageFileSize"),

                Aggregation.project()
                        .and("_id").as("bucketName")
                        .and("totalFiles").as("totalFiles")
                        .and("totalStorage").as("totalStorage")
                        .and("averageFileSize").as("averageFileSize"),

                Aggregation.sort(
                        Sort.Direction.DESC,
                        "totalStorage"
                )

        );

        AggregationResults<BucketAnalyticsResponse> results =
                mongoTemplate.aggregate(
                        aggregation,
                        FileMetadata.class,
                        BucketAnalyticsResponse.class
                );

        return results.getMappedResults();
    }

    @Override
    public List<StorageGrowthResponse> findStorageGrowth() {

        Aggregation aggregation = Aggregation.newAggregation(

                Aggregation.match(
                        Criteria.where("status").is(FileStatus.ACTIVE)
                ),

                Aggregation.project("fileSize", "uploadedAt")
                        .and(DateOperators.Year.yearOf("uploadedAt")).as("year")
                        .and(DateOperators.Month.monthOf("uploadedAt")).as("month"),

                Aggregation.group("year", "month")
                        .count().as("uploadedFiles")
                        .sum("fileSize").as("totalStorage"),

                Aggregation.project()
                        .and("_id.year").as("year")
                        .and("_id.month").as("month")
                        .and("uploadedFiles").as("uploadedFiles")
                        .and("totalStorage").as("totalStorage"),

                Aggregation.sort(
                        Sort.by(
                                Sort.Order.asc("year"),
                                Sort.Order.asc("month")
                        )
                )

        );

        AggregationResults<StorageGrowthResponse> results =
                mongoTemplate.aggregate(
                        aggregation,
                        FileMetadata.class,
                        StorageGrowthResponse.class
                );

        return results.getMappedResults();
    }

}