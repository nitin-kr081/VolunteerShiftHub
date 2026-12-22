package edu.sst.volunteershifthub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sst.volunteershifthub.model.VolunteerShift;

public interface VolunteerShiftRepository extends JpaRepository<VolunteerShift, Long> {

}