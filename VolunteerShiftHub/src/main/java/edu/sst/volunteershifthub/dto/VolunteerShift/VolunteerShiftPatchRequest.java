package edu.sst.volunteershifthub.dto.VolunteerShift;

import java.util.List;

import jakarta.validation.constraints.Positive;

public class VolunteerShiftPatchRequest {

    private String title;

    private String description;

    private List<String> causeTags;

    @Positive(message = "Organizer ID must be positive")
    private Long ownerId;

    public VolunteerShiftPatchRequest() {
    }

    // Getters and setters

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getCauseTags() {
        return causeTags;
    }

    public void setCauseTags(List<String> causeTags) {
        this.causeTags = causeTags;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }
}