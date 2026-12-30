
package edu.sst.volunteershifthub.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import edu.sst.volunteershifthub.model.OrganizerProfile;

public interface OrganizerProfileRepository extends JpaRepository<OrganizerProfile, Long> {

    Optional<OrganizerProfile> findByEmailIgnoreCase(String email);

    @Query(
        value = "SELECT DISTINCT o FROM OrganizerProfile o JOIN o.causes c WHERE LOWER(c) = LOWER(:tag)",
        countQuery = "SELECT COUNT(DISTINCT o) FROM OrganizerProfile o JOIN o.causes c WHERE LOWER(c) = LOWER(:tag)"
    )
    Page<OrganizerProfile> findDistinctByTag(@Param("tag") String tag, Pageable pageable);

}
