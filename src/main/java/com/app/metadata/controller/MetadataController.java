package com.app.metadata.controller;

import com.app.metadata.service.MetadataService;
import com.app.storage.entity.FileMetadata;
import com.app.storage.entity.FileStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/metadata")
@Tag(name = "Metadata Management",
        description = "APIs for searching, filtering and retrieving stored file metadata.")
public class MetadataController {

    private final MetadataService service;

    public MetadataController(MetadataService service) {
        this.service = service;
    }

    @Operation(summary = "Get all metadata",
            description = "Returns paginated metadata for all uploaded files.")
    @GetMapping
    public Page<FileMetadata> getAll(@RequestParam(defaultValue = "0")
                                         @Parameter(description = "Page number") int page,

                                     @RequestParam(defaultValue = "10")
                                        @Parameter(description = "Number of records per page") int size,

                                     @RequestParam(defaultValue = "uploadedAt")
                                         @Parameter(description = "Field used for sorting") String sortBy,

                                     @RequestParam(defaultValue = "desc")
                                         @Parameter(description = "Sorting direction (asc or desc)") String direction) {

        return service.getAllFiles(page, size, sortBy, direction);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get metadata by ID",
            description = "Returns metadata for the specified file identifier.")
    public FileMetadata getById(@PathVariable @Parameter(description = "Unique metadata identifier") String id) {
        return service.getById(id);
    }


    @GetMapping("/search")
    @Operation(summary = "Search metadata by filename",
            description = "Searches metadata using the original filename.")
    public Page<FileMetadata> searchByName(@RequestParam
                                               @Parameter(description = "Original filename") String name,

                                           @RequestParam(defaultValue = "0")
                                               @Parameter(description = "Page number") int page,

                                           @RequestParam(defaultValue = "10")
                                               @Parameter(description = "Number of records per page") int size) {

        return service.searchByFileName(name, page, size);
    }

    @GetMapping("/bucket/{bucketName}")
    @Operation(summary = "Get metadata by bucket",
            description = "Returns metadata belonging to a specific bucket.")
    public Page<FileMetadata> searchByBucket(@PathVariable
                                                 @Parameter(description = "Bucket name") String bucketName,

                                             @RequestParam(defaultValue = "0")
                                                @Parameter(description = "Page number") int page,

                                             @RequestParam(defaultValue = "10")
                                                 @Parameter(description = "Number of records per page") int size) {

        return service.searchByBucket(bucketName, page, size);
    }

    @GetMapping("/user/{uploadedBy}")
    @Operation(summary = "Get metadata by uploader",
              description = "Returns metadata uploaded by a specific user.")
    public Page<FileMetadata> searchByUser(@PathVariable
                                               @Parameter(description = "Uploader name") String uploadedBy,

                                           @RequestParam(defaultValue = "0")
                                               @Parameter(description = "Page number") int page,

                                           @RequestParam(defaultValue = "10")
                                               @Parameter(description = "Number of records per page") int size) {

        return service.searchByUser(uploadedBy, page, size);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get metadata by file status",
                description = "Returns metadata filtered by file status.")
    public Page<FileMetadata> searchByStatus(@PathVariable
                                                 @Parameter(description = "File type (IMAGE, VIDEO, AUDIO, PDF, WORD, EXCEL, etc.)")
                                                 FileStatus status,

                                             @RequestParam(defaultValue = "0")
                                                @Parameter(description = "Page number") int page,

                                             @RequestParam(defaultValue = "10")
                                                 @Parameter(description = "Number of records per page") int size) {

        return service.searchByStatus(status, page, size);
    }

    @GetMapping("/type/{fileType}")
    @Operation(summary = "Get metadata by file type",
                description = "Returns metadata filtered by file type.")
    public Page<FileMetadata> searchByFileType(@PathVariable
                                                   @Parameter(description = "File type (IMAGE, VIDEO, AUDIO, PDF, WORD, EXCEL, etc.)")
                                                   String fileType,

                                               @RequestParam(defaultValue = "0")
                                                   @Parameter(description = "Page number") int page,

                                               @RequestParam(defaultValue = "10")
                                                   @Parameter(description = "Number of records per page") int size) {

        return service.searchByFileType(fileType, page, size);
    }

    @GetMapping("/count")
    @Operation(summary = "Get total metadata count",
                description = "Returns the total number of stored metadata records.")
    public long count() {
        return service.count();
    }

    @GetMapping("/bucket/{bucketName}/count")
    @Operation(summary = "Get metadata count by bucket",
                description = "Returns the total number of metadata records stored in a specific bucket.")
    public long countByBucket(@PathVariable @Parameter(description = "Bucket name") String bucketName) {
        return service.countByBucket(bucketName);
    }
}