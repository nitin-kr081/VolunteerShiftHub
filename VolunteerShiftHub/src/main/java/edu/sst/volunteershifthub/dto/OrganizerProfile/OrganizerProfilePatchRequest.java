package edu.sst.volunteershifthub.dto.OrganizerProfile;

import java.util.List;

import jakarta.validation.constraints.Email;

public class OrganizerProfilePatchRequest {

    private String organizationName;

    @Email(message = "Enter a valid email address")
    private String email;

    private String mission;

    private List<String> causes;

    public OrganizerProfilePatchRequest() {
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMission() {
        return mission;
    }

    public void setMission(String mission) {
        this.mission = mission;
    }

    public List<String> getCauses() {
        return causes;
    }

    public void setCauses(List<String> causes) {
        this.causes = causes;
    }
}
