package edu.sst.volunteershifthub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sst.volunteershifthub.model.OrganizerProfile;

public interface OrganizerProfileRepository extends JpaRepository<OrganizerProfile, Long> {

    Optional<OrganizerProfile> findByEmail(String email);

}