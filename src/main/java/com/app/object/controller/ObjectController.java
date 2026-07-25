package com.app.object.controller;

import com.app.metadata.exception.MetadataNotFoundException;
import com.app.object.dto.CopyRequest;
import com.app.object.dto.MoveRequest;
import com.app.object.dto.RenameRequest;
import com.app.object.service.ObjectService;
import com.app.object.validator.UploadValidator;
import com.app.storage.entity.FileMetadata;
import com.app.storage.repository.FileMetadataRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/api/objects")
@Tag(name = "Object Storage", description = "APIs for uploading, downloading and managing stored objects.")
public class ObjectController {

    private final ObjectService objectService;
    private final FileMetadataRepository repository;

    public ObjectController(ObjectService objectService, FileMetadataRepository repository) {
        this.objectService = objectService;
        this.repository = repository;
    }

    @PostMapping("/upload")
    @Operation(summary = "Upload an object",
            description = "Uploads a file into the specified bucket and stores its metadata.")
    public ResponseEntity<FileMetadata> upload(

            @Parameter(description = "File to upload")
            @RequestParam MultipartFile file,

            @Parameter(description = "Destination bucket name")
            @RequestParam String bucketName,

            @Parameter(description = "Name of the user uploading the file")
            @RequestParam String uploadedBy
    ) {

        UploadValidator.validate(file, bucketName, uploadedBy);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(objectService.upload(file, bucketName, uploadedBy));
    }

    @GetMapping("/download/{id}")
    @Operation(summary = "Download an object",
            description = "Downloads a stored object using its metadata identifier.")
    public ResponseEntity<InputStreamResource> download(
            @Parameter(description = "Unique metadata identifier")
            @PathVariable String id) {

        FileMetadata metadata = repository.findById(id).orElseThrow(() -> new MetadataNotFoundException(id));

        InputStream stream = objectService.download(id);

        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + metadata.getOriginalName() + "\"").contentType(MediaType.APPLICATION_OCTET_STREAM).body(new InputStreamResource(stream));
    }

    @GetMapping
    @Operation(summary = "List objects in a bucket",
            description = "Returns all object names stored inside the specified bucket.")
    public List<String> listObjects(@Parameter(description = "Bucket name")
                                    @RequestParam String bucketName) {

        return objectService.listObjects(bucketName);
    }


    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an object", description = "Deletes an object and its associated metadata.")
    public ResponseEntity<String> delete(@Parameter(description = "Unique metadata identifier")
                                         @PathVariable String id) {
        objectService.delete(id);
        return ResponseEntity.ok("Deleted Successfully");
    }

    @PostMapping("/copy")
    @Operation(summary = "Copy an object", description = "Copies an object from one bucket to another.")
    public ResponseEntity<String> copy(@Valid @RequestBody CopyRequest request) {
        objectService.copy(request);
        return ResponseEntity.ok("Copied Successfully");
    }

    @PostMapping("/move")
    @Operation(summary = "Move an object", description = "Moves an object from one bucket to another.")
    public ResponseEntity<String> move(@Valid @RequestBody MoveRequest request) {
        objectService.move(request);
        return ResponseEntity.ok("Moved Successfully");
    }

    @PostMapping("/rename")
    @Operation(summary = "Rename an object", description = "Renames an existing stored object.")
    public ResponseEntity<String> rename(@Valid @RequestBody RenameRequest request) {
        objectService.rename(request);
        return ResponseEntity.ok("Renamed Successfully");
    }
}