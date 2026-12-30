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

import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftCreateRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftPatchRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftReplaceRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftResponse;
import edu.sst.volunteershifthub.dto.VolunteerShiftPageResponse;
import edu.sst.volunteershifthub.service.VolunteerShiftService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Validated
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
    public VolunteerShiftPageResponse findAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {

        return volunteerShiftService.findAll(page, size);
    }

    // Get volunteer shift by ID
    @GetMapping("/{id}")
    public VolunteerShiftResponse findById(
            @PathVariable @Positive(message = "Shift ID must be positive") Long id) {
        return volunteerShiftService.findById(id);
    }

    // Replace volunteer shift
    @PutMapping("/{id}")
    public VolunteerShiftResponse replace(
            @PathVariable @Positive(message = "Shift ID must be positive") Long id,
            @Valid @RequestBody VolunteerShiftReplaceRequest request) {
        return volunteerShiftService.replace(id, request);
    }

    // Partially update volunteer shift
    @PatchMapping("/{id}")
    public VolunteerShiftResponse patch(
            @PathVariable @Positive(message = "Shift ID must be positive") Long id,
            @Valid @RequestBody VolunteerShiftPatchRequest request) {
        return volunteerShiftService.patch(id, request);
    }

    // Search volunteer shifts by cause tag
    @GetMapping("/search")
    public VolunteerShiftPageResponse searchByTag(
            @RequestParam
            @NotBlank(message = "Search tag is required")
            @Size(max = 40, message = "Search tag cannot exceed 40 characters") String tag,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {

        return volunteerShiftService.searchByTag(tag.trim(), page, size);
    }

    // Get all shifts belonging to an organizer
    @GetMapping("/by-owner/{ownerId}")
    public VolunteerShiftPageResponse findByOwnerId(
            @PathVariable @Positive(message = "Organizer ID must be positive") Long ownerId,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {

        return volunteerShiftService.findByOwnerId(ownerId, page, size);
    }

}
