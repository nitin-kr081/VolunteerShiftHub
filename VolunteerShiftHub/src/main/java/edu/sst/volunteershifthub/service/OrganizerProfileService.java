package edu.sst.volunteershifthub.service;

import edu.sst.volunteershifthub.dto.OrganizerProfile.OrganizerProfileCreateRequest;
import edu.sst.volunteershifthub.dto.OrganizerProfile.OrganizerProfilePatchRequest;
import edu.sst.volunteershifthub.dto.OrganizerProfile.OrganizerProfileReplaceRequest;
import edu.sst.volunteershifthub.dto.OrganizerProfile.OrganizerProfileResponse;
import edu.sst.volunteershifthub.dto.OrganizerProfilePageResponse;

public interface OrganizerProfileService {

    OrganizerProfileResponse create(OrganizerProfileCreateRequest request);

    OrganizerProfilePageResponse findAll(int page, int size);

    OrganizerProfileResponse findById(Long id);

    OrganizerProfileResponse replace(Long id, OrganizerProfileReplaceRequest request);

    OrganizerProfileResponse patch(Long id, OrganizerProfilePatchRequest request);

    OrganizerProfilePageResponse searchByTag(String tag, int page, int size);
}