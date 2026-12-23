package edu.sst.volunteershifthub.dto.VolunteerShift;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class VolunteerShiftPatchRequest {

    private String title;
    private boolean titleProvided;

    private String description;
    private boolean descriptionProvided;

    @Size(max = 10, message = "You can provide a maximum of 10 cause tags")
    private List<
            @NotBlank(message = "Cause tag cannot be blank")
            @Size(min = 1, max = 40, message = "Each cause tag must be between 1 and 40 characters") String> causeTags;
    private boolean causeTagsProvided;

    @Positive(message = "Organizer ID must be positive")
    private Long ownerId;
    private boolean ownerIdProvided;

    public VolunteerShiftPatchRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.titleProvided = true;
        this.title = title == null ? null : title.trim();
    }

    public boolean isTitleProvided() {
        return titleProvided;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.descriptionProvided = true;
        this.description = description == null ? null : description.trim();
    }

    public boolean isDescriptionProvided() {
        return descriptionProvided;
    }

    public List<String> getCauseTags() {
        return causeTags;
    }

    public void setCauseTags(List<String> causeTags) {
        this.causeTagsProvided = true;
        this.causeTags = causeTags == null ? null
                : causeTags.stream()
                        .map(tag -> tag == null ? null : tag.trim())
                        .toList();
    }

    public boolean isCauseTagsProvided() {
        return causeTagsProvided;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerIdProvided = true;
        this.ownerId = ownerId;
    }

    public boolean isOwnerIdProvided() {
        return ownerIdProvided;
    }
}
