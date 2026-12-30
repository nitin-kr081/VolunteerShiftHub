package edu.sst.volunteershifthub.controller;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import edu.sst.volunteershifthub.dto.OrganizerProfile.OrganizerProfileCreateRequest;
import edu.sst.volunteershifthub.dto.OrganizerProfile.OrganizerProfilePatchRequest;
import edu.sst.volunteershifthub.dto.OrganizerProfile.OrganizerProfileReplaceRequest;
import edu.sst.volunteershifthub.dto.OrganizerProfile.OrganizerProfileResponse;
import edu.sst.volunteershifthub.dto.OrganizerProfilePageResponse;
import edu.sst.volunteershifthub.service.OrganizerProfileService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Validated
@RestController
@RequestMapping("/api/profiles")
public class OrganizerProfileController {

    private final OrganizerProfileService organizerProfileService;

    public OrganizerProfileController(OrganizerProfileService organizerProfileService) {
        this.organizerProfileService = organizerProfileService;
    }

    // Create organizer profile
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrganizerProfileResponse create(
            @Valid @RequestBody OrganizerProfileCreateRequest request) {
        return organizerProfileService.create(request);
    }

    // Get all organizer profiles
    @GetMapping
    public OrganizerProfilePageResponse findAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {

        return organizerProfileService.findAll(page, size);
    }

    // Get organizer profile by ID
    @GetMapping("/{id}")
    public OrganizerProfileResponse findById(
            @PathVariable @Positive(message = "Profile ID must be positive") Long id) {
        return organizerProfileService.findById(id);
    }

    // Replace organizer profile
    @PutMapping("/{id}")
    public OrganizerProfileResponse replace(
            @PathVariable @Positive(message = "Profile ID must be positive") Long id,
            @Valid @RequestBody OrganizerProfileReplaceRequest request) {
        return organizerProfileService.replace(id, request);
    }

    // Partially update organizer profile
    @PatchMapping("/{id}")
    public OrganizerProfileResponse patch(
            @PathVariable @Positive(message = "Profile ID must be positive") Long id,
            @Valid @RequestBody OrganizerProfilePatchRequest request) {
        return organizerProfileService.patch(id, request);
    }

    // Search organizer profiles by cause tag
    @GetMapping("/search")
    public OrganizerProfilePageResponse searchByTag(
            @RequestParam
            @NotBlank(message = "Search tag is required")
            @Size(max = 40, message = "Search tag cannot exceed 40 characters") String tag,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {

        return organizerProfileService.searchByTag(tag.trim(), page, size);
    }
}
