package edu.sst.volunteershifthub.service;

import java.util.List;

import edu.sst.volunteershifthub.dto.VolunteerShift.*;

public interface VolunteerShiftService {

    VolunteerShiftResponse create(VolunteerShiftCreateRequest request);

    List<VolunteerShiftResponse> findAll();

    VolunteerShiftResponse findById(Long id);

    VolunteerShiftResponse replace(Long id, VolunteerShiftReplaceRequest request);

    VolunteerShiftResponse patch(Long id, VolunteerShiftPatchRequest request);

    List<VolunteerShiftResponse> searchByTag(String tag);

    List<VolunteerShiftResponse> findByOwnerId(Long ownerId);
}