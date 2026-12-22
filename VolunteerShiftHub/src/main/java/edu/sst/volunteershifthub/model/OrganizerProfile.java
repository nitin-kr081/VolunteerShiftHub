package edu.sst.volunteershifthub.model;

import java.util.ArrayList;
import java.util.List;

public class OrganizerProfile {

    private Long id;

    private String organizationName;

    private String email;

    private String mission;

    private List<String> causes = new ArrayList<>();

    private List<VolunteerShift> volunteerShifts = new ArrayList<>();

    public OrganizerProfile() {
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<VolunteerShift> getVolunteerShifts() {
        return volunteerShifts;
    }

    public void setVolunteerShifts(List<VolunteerShift> volunteerShifts) {
        this.volunteerShifts = volunteerShifts;
    }
}
