package edu.sst.volunteershifthub.service;

import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftCreateRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftPatchRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftReplaceRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftResponse;
import edu.sst.volunteershifthub.dto.VolunteerShiftPageResponse;

public interface VolunteerShiftService {

    VolunteerShiftResponse create(VolunteerShiftCreateRequest request);

    VolunteerShiftPageResponse findAll(int page, int size);

    VolunteerShiftResponse findById(Long id);

    VolunteerShiftResponse replace(Long id, VolunteerShiftReplaceRequest request);

    VolunteerShiftResponse patch(Long id, VolunteerShiftPatchRequest request);

    VolunteerShiftPageResponse searchByTag(String tag, int page, int size);

    VolunteerShiftPageResponse findByOwnerId(Long ownerId, int page, int size);
}
