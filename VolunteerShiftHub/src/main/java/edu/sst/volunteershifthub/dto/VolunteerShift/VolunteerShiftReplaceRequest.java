package edu.sst.volunteershifthub.dto.VolunteerShift;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class VolunteerShiftReplaceRequest {

    @NotBlank(message = "Shift title is required")
    @Size(min = 2, max = 100, message = "Shift title must be between 2 and 100 characters")
    private String title;

    @NotBlank(message = "Shift description is required")
    @Size(min = 5, max = 1000, message = "Shift description must be between 5 and 1000 characters")
    private String description;

    @NotNull(message = "Cause tags array is required")
    @Size(max = 10, message = "You can provide a maximum of 10 cause tags")
    private List<
            @NotBlank(message = "Cause tag cannot be blank")
            @Size(min = 1, max = 40, message = "Each cause tag must be between 1 and 40 characters") String> causeTags;

    @NotNull(message = "Organizer ID is required")
    @Positive(message = "Organizer ID must be positive")
    private Long ownerId;

    public VolunteerShiftReplaceRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    public List<String> getCauseTags() {
        return causeTags;
    }

    public void setCauseTags(List<String> causeTags) {
        this.causeTags = causeTags == null ? null
                : causeTags.stream()
                        .map(tag -> tag == null ? null : tag.trim())
                        .toList();
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }
}
