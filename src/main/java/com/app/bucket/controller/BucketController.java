package com.app.bucket.controller;

import com.app.bucket.dto.BucketRequest;
import com.app.bucket.service.BucketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buckets")
@Tag(name = "Bucket Management", description = "APIs for creating, deleting and managing storage buckets.")
public class BucketController {

    private final BucketService bucketService;

    public BucketController(BucketService bucketService) {
        this.bucketService = bucketService;
    }

    @Operation(summary = "Create a new bucket",
            description = "Creates a new storage bucket if it does not already exist.")
    @PostMapping
    public ResponseEntity<String> createBucket(@Valid @RequestBody BucketRequest request) {
        bucketService.createBucket(request.getBucketName());
        return ResponseEntity.ok("Bucket created successfully");
    }

    @Operation(summary = "Delete a bucket", description = "Deletes an existing storage bucket.")
    @DeleteMapping("/{bucketName}")
    public ResponseEntity<String> deleteBucket(@Parameter(description = "Name of the bucket to delete")
                                                   @PathVariable String bucketName) {
        bucketService.deleteBucket(bucketName);
        return ResponseEntity.ok("Bucket deleted successfully");
    }

    @Operation(summary = "List all buckets", description = "Returns all available storage buckets.")
    @GetMapping
    public ResponseEntity<List<String>> getBuckets() {
        return ResponseEntity.ok(bucketService.getAllBuckets());
    }
}