package edu.sst.volunteershifthub.service;

import java.util.List;

import edu.sst.volunteershifthub.dto.OrganizerProfile.*;

public interface OrganizerProfileService {

    OrganizerProfileResponse create(OrganizerProfileCreateRequest request);

    List<OrganizerProfileResponse> findAll();

    OrganizerProfileResponse findById(Long id);

    OrganizerProfileResponse replace(Long id, OrganizerProfileReplaceRequest request);

    OrganizerProfileResponse patch(Long id, OrganizerProfilePatchRequest request);

    List<OrganizerProfileResponse> searchByTag(String tag);
}