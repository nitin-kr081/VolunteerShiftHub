package edu.sst.volunteershifthub.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="organizer_profiles")
public class OrganizerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String organizationName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String mission;

    @ElementCollection
    @CollectionTable(
        name = "organizer_causes",
        joinColumns = @JoinColumn(name = "organizer_id")
    )
    private List<String> causes = new ArrayList<>();

    @OneToMany(
        mappedBy = "owner",
        fetch = FetchType.LAZY,
        cascade = CascadeType.ALL
    )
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
