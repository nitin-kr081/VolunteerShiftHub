package edu.sst.volunteershifthub.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import edu.sst.volunteershifthub.dto.VolunteerShift.*;
import edu.sst.volunteershifthub.service.VolunteerShiftService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/listings")
public class VolunteerShiftController {

    private final VolunteerShiftService volunteerShiftService;

    public VolunteerShiftController(VolunteerShiftService volunteerShiftService) {
        this.volunteerShiftService = volunteerShiftService;
    }

    // Create volunteer shift
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VolunteerShiftResponse create(
            @Valid @RequestBody VolunteerShiftCreateRequest request) {
        return volunteerShiftService.create(request);
    }

    // Get all volunteer shifts
    @GetMapping
    public List<VolunteerShiftResponse> findAll() {
        return volunteerShiftService.findAll();
    }

    // Get volunteer shift by ID
    @GetMapping("/{id}")
    public VolunteerShiftResponse findById(@PathVariable Long id) {
        return volunteerShiftService.findById(id);
    }

    // Replace volunteer shift
    @PutMapping("/{id}")
    public VolunteerShiftResponse replace(
            @PathVariable Long id,
            @Valid @RequestBody VolunteerShiftReplaceRequest request) {
        return volunteerShiftService.replace(id, request);
    }

    // Partially update volunteer shift
    @PatchMapping("/{id}")
    public VolunteerShiftResponse patch(
            @PathVariable Long id,
            @Valid @RequestBody VolunteerShiftPatchRequest request) {
        return volunteerShiftService.patch(id, request);
    }

    // Search volunteer shifts by cause tag
    @GetMapping("/search")
    public List<VolunteerShiftResponse> searchByTag(@RequestParam String tag) {
        return volunteerShiftService.searchByTag(tag);
    }

    // Get all shifts belonging to an organizer
    @GetMapping("/by-owner/{ownerId}")
    public List<VolunteerShiftResponse> findByOwnerId(@PathVariable Long ownerId) {
        return volunteerShiftService.findByOwnerId(ownerId);
    }
}