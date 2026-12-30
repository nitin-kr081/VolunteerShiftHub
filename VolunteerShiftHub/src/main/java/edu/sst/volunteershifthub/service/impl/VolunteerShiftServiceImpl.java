package edu.sst.volunteershifthub.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftCreateRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftPatchRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftReplaceRequest;
import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftResponse;
import edu.sst.volunteershifthub.dto.VolunteerShiftPageResponse;
import edu.sst.volunteershifthub.model.OrganizerProfile;
import edu.sst.volunteershifthub.model.VolunteerShift;
import edu.sst.volunteershifthub.repository.OrganizerProfileRepository;
import edu.sst.volunteershifthub.repository.VolunteerShiftRepository;
import edu.sst.volunteershifthub.service.VolunteerShiftService;

@Service
public class VolunteerShiftServiceImpl implements VolunteerShiftService {

    private final VolunteerShiftRepository volunteerShiftRepository;
    private final OrganizerProfileRepository organizerProfileRepository;

    public VolunteerShiftServiceImpl(
            VolunteerShiftRepository volunteerShiftRepository,
            OrganizerProfileRepository organizerProfileRepository) {
        this.volunteerShiftRepository = volunteerShiftRepository;
        this.organizerProfileRepository = organizerProfileRepository;
    }

    @Override
    public VolunteerShiftResponse create(VolunteerShiftCreateRequest request) {

        if (!organizerProfileRepository.existsById(request.getOwnerId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Organizer profile not found");
        }

        OrganizerProfile owner = organizerProfileRepository.findById(request.getOwnerId()).get();

        VolunteerShift shift = new VolunteerShift();
        shift.setTitle(request.getTitle());
        shift.setDescription(request.getDescription());
        shift.setCauseTags(request.getCauseTags());
        shift.setOwner(owner);

        VolunteerShift savedShift = volunteerShiftRepository.save(shift);

        VolunteerShiftResponse response = new VolunteerShiftResponse();
        response.setId(savedShift.getId());
        response.setTitle(savedShift.getTitle());
        response.setDescription(savedShift.getDescription());
        response.setCauseTags(savedShift.getCauseTags());
        response.setOwnerId(savedShift.getOwner().getId());

        return response;
    }

    @Override
    public VolunteerShiftPageResponse findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<VolunteerShift> shifts = volunteerShiftRepository.findAll(pageable);
        Page<VolunteerShiftResponse> responsePage = shifts.map(shift -> {
            VolunteerShiftResponse response = new VolunteerShiftResponse();
            response.setId(shift.getId());
            response.setTitle(shift.getTitle());
            response.setDescription(shift.getDescription());
            response.setCauseTags(shift.getCauseTags());
            response.setOwnerId(shift.getOwner().getId());
            return response;
        });

        return VolunteerShiftPageResponse.of(responsePage);
    }

    @Override
    public VolunteerShiftResponse findById(Long id) {

        if (!volunteerShiftRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Volunteer shift not found");
        }

        VolunteerShift shift = volunteerShiftRepository.findById(id).get();

        VolunteerShiftResponse response = new VolunteerShiftResponse();
        response.setId(shift.getId());
        response.setTitle(shift.getTitle());
        response.setDescription(shift.getDescription());
        response.setCauseTags(shift.getCauseTags());
        response.setOwnerId(shift.getOwner().getId());

        return response;
    }

    @Override
    public VolunteerShiftResponse replace(Long id, VolunteerShiftReplaceRequest request) {

        if (!volunteerShiftRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Volunteer shift not found");
        }

        if (!organizerProfileRepository.existsById(request.getOwnerId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Organizer profile not found");
        }

        VolunteerShift shift = volunteerShiftRepository.findById(id).get();
        OrganizerProfile owner = organizerProfileRepository.findById(request.getOwnerId()).get();

        shift.setTitle(request.getTitle());
        shift.setDescription(request.getDescription());
        shift.setCauseTags(request.getCauseTags());
        shift.setOwner(owner);

        VolunteerShift updatedShift = volunteerShiftRepository.save(shift);

        VolunteerShiftResponse response = new VolunteerShiftResponse();
        response.setId(updatedShift.getId());
        response.setTitle(updatedShift.getTitle());
        response.setDescription(updatedShift.getDescription());
        response.setCauseTags(updatedShift.getCauseTags());
        response.setOwnerId(updatedShift.getOwner().getId());

        return response;
    }

    @Override
    public VolunteerShiftResponse patch(Long id, VolunteerShiftPatchRequest request) {

        if (!volunteerShiftRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Volunteer shift not found");
        }

        VolunteerShift shift = volunteerShiftRepository.findById(id).get();

        if (request.getTitle() != null) {
            if (request.getTitle().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Title cannot be blank");
            }
            shift.setTitle(request.getTitle());
        }

        if (request.getDescription() != null) {
            if (request.getDescription().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Description cannot be blank");
            }
            shift.setDescription(request.getDescription());
        }

        if (request.getCauseTags() != null) {
            if (request.getCauseTags().isEmpty()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Cause tags cannot be empty");
            }
            shift.setCauseTags(request.getCauseTags());
        }

        if (request.getOwnerId() != null) {
            if (!organizerProfileRepository.existsById(request.getOwnerId())) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Organizer profile not found");
            }

            OrganizerProfile owner = organizerProfileRepository.findById(request.getOwnerId()).get();
            shift.setOwner(owner);
        }

        VolunteerShift updatedShift = volunteerShiftRepository.save(shift);

        VolunteerShiftResponse response = new VolunteerShiftResponse();
        response.setId(updatedShift.getId());
        response.setTitle(updatedShift.getTitle());
        response.setDescription(updatedShift.getDescription());
        response.setCauseTags(updatedShift.getCauseTags());
        response.setOwnerId(updatedShift.getOwner().getId());

        return response;
    }

    @Override
    public VolunteerShiftPageResponse searchByTag(String tag, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<VolunteerShift> shifts = volunteerShiftRepository.findDistinctByTag(tag, pageable);
        Page<VolunteerShiftResponse> responsePage = shifts.map(shift -> {
            VolunteerShiftResponse response = new VolunteerShiftResponse();
            response.setId(shift.getId());
            response.setTitle(shift.getTitle());
            response.setDescription(shift.getDescription());
            response.setCauseTags(shift.getCauseTags());
            response.setOwnerId(shift.getOwner().getId());
            return response;
        });

        return VolunteerShiftPageResponse.of(responsePage);
    }

    @Override
    public VolunteerShiftPageResponse findByOwnerId(Long ownerId, int page, int size) {
        if (!organizerProfileRepository.existsById(ownerId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizer profile not found");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<VolunteerShift> shifts = volunteerShiftRepository.findByOwner_Id(ownerId, pageable);
        Page<VolunteerShiftResponse> responsePage = shifts.map(shift -> {
            VolunteerShiftResponse response = new VolunteerShiftResponse();
            response.setId(shift.getId());
            response.setTitle(shift.getTitle());
            response.setDescription(shift.getDescription());
            response.setCauseTags(shift.getCauseTags());
            response.setOwnerId(shift.getOwner().getId());
            return response;
        });

        return VolunteerShiftPageResponse.of(responsePage);
    }

}
