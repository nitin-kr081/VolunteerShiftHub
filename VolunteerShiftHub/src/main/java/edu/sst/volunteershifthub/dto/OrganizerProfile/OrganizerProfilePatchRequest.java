package edu.sst.volunteershifthub.dto.OrganizerProfile;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class OrganizerProfilePatchRequest {

    private String organizationName;
    private boolean organizationNameProvided;

    @Email(message = "Enter a valid email address")
    @Size(max = 254, message = "Email cannot exceed 254 characters")
    private String email;
    private boolean emailProvided;

    private String mission;
    private boolean missionProvided;

    @Size(max = 10, message = "You can provide a maximum of 10 causes")
    private List<
            @NotBlank(message = "Cause cannot be blank")
            @Size(min = 1, max = 40, message = "Each cause must be between 1 and 40 characters") String> causes;
    private boolean causesProvided;

    public OrganizerProfilePatchRequest() {
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationNameProvided = true;
        this.organizationName = organizationName == null ? null : organizationName.trim();
    }

    public boolean isOrganizationNameProvided() {
        return organizationNameProvided;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.emailProvided = true;
        this.email = email == null ? null : email.trim();
    }

    public boolean isEmailProvided() {
        return emailProvided;
    }

    public String getMission() {
        return mission;
    }

    public void setMission(String mission) {
        this.missionProvided = true;
        this.mission = mission == null ? null : mission.trim();
    }

    public boolean isMissionProvided() {
        return missionProvided;
    }

    public List<String> getCauses() {
        return causes;
    }

    public void setCauses(List<String> causes) {
        this.causesProvided = true;
        this.causes = causes == null ? null
                : causes.stream()
                        .map(cause -> cause == null ? null : cause.trim())
                        .toList();
    }

    public boolean isCausesProvided() {
        return causesProvided;
    }
}
