package edu.sst.volunteershifthub.dto.OrganizerProfile;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class OrganizerProfileReplaceRequest {

    @NotBlank(message = "Organization name is required")
    @Size(min = 2, max = 100, message = "Organization name must be between 2 and 100 characters")
    private String organizationName;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Size(max = 254, message = "Email cannot exceed 254 characters")
    private String email;

    @NotBlank(message = "Mission is required")
    @Size(min = 5, max = 1000, message = "Mission must be between 5 and 1000 characters")
    private String mission;

    @NotNull(message = "Causes array is required")
    @Size(max = 10, message = "You can provide a maximum of 10 causes")
    private List<
            @NotBlank(message = "Cause cannot be blank")
            @Size(min = 1, max = 40, message = "Each cause must be between 1 and 40 characters") String> causes;

    public OrganizerProfileReplaceRequest() {
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName == null ? null : organizationName.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    public String getMission() {
        return mission;
    }

    public void setMission(String mission) {
        this.mission = mission == null ? null : mission.trim();
    }

    public List<String> getCauses() {
        return causes;
    }

    public void setCauses(List<String> causes) {
        this.causes = causes == null ? null
                : causes.stream()
                        .map(cause -> cause == null ? null : cause.trim())
                        .toList();
    }
}
