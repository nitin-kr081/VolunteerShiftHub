package edu.sst.volunteershifthub.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import edu.sst.volunteershifthub.dto.OrganizerProfile.*;
import edu.sst.volunteershifthub.model.OrganizerProfile;
import edu.sst.volunteershifthub.repository.OrganizerProfileRepository;
import edu.sst.volunteershifthub.service.OrganizerProfileService;

@Service
public class OrganizerProfileServiceImpl implements OrganizerProfileService {

    private final OrganizerProfileRepository organizerProfileRepository;

    public OrganizerProfileServiceImpl(OrganizerProfileRepository organizerProfileRepository) {
        this.organizerProfileRepository = organizerProfileRepository;
    }

    @Override
    public OrganizerProfileResponse create(OrganizerProfileCreateRequest request) {
        if (organizerProfileRepository.findByEmailIgnoreCase(request.getEmail()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An organizer with this email already exists"
            );
        }
        OrganizerProfile organizerProfile = new OrganizerProfile();
        organizerProfile.setOrganizationName(request.getOrganizationName());
        organizerProfile.setEmail(request.getEmail());
        organizerProfile.setMission(request.getMission());
        organizerProfile.setCauses(request.getCauses());

        OrganizerProfile savedProfile = organizerProfileRepository.save(organizerProfile);
        OrganizerProfileResponse response = new OrganizerProfileResponse();
        response.setId(savedProfile.getId());
        response.setOrganizationName(savedProfile.getOrganizationName());
        response.setEmail(savedProfile.getEmail());
        response.setMission(savedProfile.getMission());
        response.setCauses(savedProfile.getCauses());

        return response;
    }

    @Override
    public List<OrganizerProfileResponse> findAll() {
        List<OrganizerProfile> profiles = organizerProfileRepository.findAll();
        return profiles.stream().map(profile -> {
            OrganizerProfileResponse response = new OrganizerProfileResponse();
            response.setId(profile.getId());
            response.setOrganizationName(profile.getOrganizationName());
            response.setEmail(profile.getEmail());
            response.setMission(profile.getMission());
            response.setCauses(profile.getCauses());
            return response;
        }).toList();
    }

    @Override
    public OrganizerProfileResponse findById(Long id) {
        if (!organizerProfileRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Organizer profile not found"
            );
        }
        OrganizerProfile profile = organizerProfileRepository.findById(id).get();
        OrganizerProfileResponse response = new OrganizerProfileResponse();
        response.setId(profile.getId());
        response.setOrganizationName(profile.getOrganizationName());
        response.setEmail(profile.getEmail());
        response.setMission(profile.getMission());
        response.setCauses(profile.getCauses());
        return response;
    }

    @Override
    public OrganizerProfileResponse replace(Long id, OrganizerProfileReplaceRequest request) {
        if (!organizerProfileRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Organizer profile not found"
            );
        }

        OrganizerProfile existingProfile = organizerProfileRepository.findByEmailIgnoreCase(request.getEmail()).orElse(null);
        if (existingProfile != null && !existingProfile.getId().equals(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An organizer with this email already exists"
            );
        }

        OrganizerProfile newProfile = organizerProfileRepository.findById(id).get();
        newProfile.setOrganizationName(request.getOrganizationName());
        newProfile.setEmail(request.getEmail());
        newProfile.setMission(request.getMission());
        newProfile.setCauses(request.getCauses());

        OrganizerProfile updatedProfile = organizerProfileRepository.save(newProfile);
        OrganizerProfileResponse response = new OrganizerProfileResponse();

        response.setId(updatedProfile.getId());
        response.setOrganizationName(updatedProfile.getOrganizationName());
        response.setEmail(updatedProfile.getEmail());
        response.setMission(updatedProfile.getMission());
        response.setCauses(updatedProfile.getCauses());

        return response;
    }

    @Override
    public OrganizerProfileResponse patch(Long id, OrganizerProfilePatchRequest request) {
        if (!organizerProfileRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Organizer profile not found"
            );
        }
        OrganizerProfile profile = organizerProfileRepository.findById(id).get();
        if (request.getOrganizationName() != null) {
            if (request.getOrganizationName().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Organization name cannot be blank"
                );
            }
            profile.setOrganizationName(request.getOrganizationName());
        }

        if (request.getEmail() != null) {
            if (request.getEmail().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Email cannot be blank"
                );
            }
            
            OrganizerProfile existingProfile = organizerProfileRepository
                    .findByEmailIgnoreCase(request.getEmail())
                    .orElse(null);

            if (existingProfile != null && !existingProfile.getId().equals(id)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "An organizer with this email already exists"
                );
            }

            profile.setEmail(request.getEmail());
        }

        if (request.getMission() != null) {
            if (request.getMission().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Mission cannot be blank"
                );
            }
            profile.setMission(request.getMission());
        }

        if (request.getCauses() != null) {
            if (request.getCauses().isEmpty()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "At least one cause is required"
                );
            }
            profile.setCauses(request.getCauses());
        }

        OrganizerProfile updatedProfile = organizerProfileRepository.save(profile);

        OrganizerProfileResponse response = new OrganizerProfileResponse();

        response.setId(updatedProfile.getId());
        response.setOrganizationName(updatedProfile.getOrganizationName());
        response.setEmail(updatedProfile.getEmail());
        response.setMission(updatedProfile.getMission());
        response.setCauses(updatedProfile.getCauses());

        return response;
    }

    @Override
    public List<OrganizerProfileResponse> searchByTag(String tag) {
        List<OrganizerProfile> profiles = organizerProfileRepository.findDistinctByTag(tag);
        return profiles.stream().map(profile -> {
            OrganizerProfileResponse response = new OrganizerProfileResponse();
            response.setId(profile.getId());
            response.setOrganizationName(profile.getOrganizationName());
            response.setEmail(profile.getEmail());
            response.setMission(profile.getMission());
            response.setCauses(profile.getCauses());
            return response;
        }).toList();
    }
}
