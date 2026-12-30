
package edu.sst.volunteershifthub.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import edu.sst.volunteershifthub.model.VolunteerShift;

public interface VolunteerShiftRepository extends JpaRepository<VolunteerShift, Long> {

    @Query(
        value = "SELECT DISTINCT s FROM VolunteerShift s JOIN s.causeTags t WHERE LOWER(t) = LOWER(:tag)",
        countQuery = "SELECT COUNT(DISTINCT s) FROM VolunteerShift s JOIN s.causeTags t WHERE LOWER(t) = LOWER(:tag)"
    )
    Page<VolunteerShift> findDistinctByTag(@Param("tag") String tag, Pageable pageable);

    Page<VolunteerShift> findByOwner_Id(Long ownerId, Pageable pageable);
}
