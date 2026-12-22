package edu.sst.volunteershifthub.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import edu.sst.volunteershifthub.dto.OrganizerProfile.*;
import edu.sst.volunteershifthub.service.OrganizerProfileService;

import jakarta.validation.Valid;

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
    public List<OrganizerProfileResponse> findAll() {
        return organizerProfileService.findAll();
    }

    // Get organizer profile by ID
    @GetMapping("/{id}")
    public OrganizerProfileResponse findById(@PathVariable Long id) {
        return organizerProfileService.findById(id);
    }

    // Replace organizer profile
    @PutMapping("/{id}")
    public OrganizerProfileResponse replace(
            @PathVariable Long id,
            @Valid @RequestBody OrganizerProfileReplaceRequest request) {
        return organizerProfileService.replace(id, request);
    }

    // Partially update organizer profile
    @PatchMapping("/{id}")
    public OrganizerProfileResponse patch(
            @PathVariable Long id,
            @Valid @RequestBody OrganizerProfilePatchRequest request) {
        return organizerProfileService.patch(id, request);
    }

    // Search organizer profiles by cause tag
    @GetMapping("/search")
    public List<OrganizerProfileResponse> searchByTag(@RequestParam String tag) {
        return organizerProfileService.searchByTag(tag);
    }
}
