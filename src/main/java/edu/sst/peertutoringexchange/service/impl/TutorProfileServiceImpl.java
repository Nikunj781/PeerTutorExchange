package edu.sst.peertutoringexchange.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import edu.sst.peertutoringexchange.dto.profile.*;
import edu.sst.peertutoringexchange.exception.EmailAlreadyExistsException;
import edu.sst.peertutoringexchange.exception.ResourceNotFoundException;
import edu.sst.peertutoringexchange.entity.TutorProfile;
import edu.sst.peertutoringexchange.repository.TutorProfileRepository;
import edu.sst.peertutoringexchange.service.TutorProfileService;

@Service
@Transactional(readOnly = true)
public class TutorProfileServiceImpl implements TutorProfileService {
    private final TutorProfileRepository tutorProfileRepository;

    public TutorProfileServiceImpl(TutorProfileRepository tutorProfileRepository) {
        this.tutorProfileRepository = tutorProfileRepository;
    }

    @Override
    @Transactional
    public TutorProfileResponse create(TutorProfileCreateRequest request) {
        checkEmailAvailable(request.getEmail(), null);
        TutorProfile profile = new TutorProfile();
        profile.setName(request.getName().trim());
        profile.setEmail(request.getEmail().trim());
        profile.setBio(request.getBio());
        profile.setTags(cleanTags(request.getTags()));
        return TutorProfileResponse.from(tutorProfileRepository.save(profile));
    }

    @Override
    public List<TutorProfileResponse> findAll() {
        return tutorProfileRepository.findAll().stream().map(TutorProfileResponse::from).toList();
    }

    @Override
    public TutorProfileResponse findById(Long id) {
        return TutorProfileResponse.from(getTutorProfile(id));
    }

    @Override
    @Transactional
    public TutorProfileResponse replace(Long id, TutorProfileReplaceRequest request) {
        TutorProfile profile = getTutorProfile(id);
        checkEmailAvailable(request.getEmail(), id);
        profile.setName(request.getName().trim());
        profile.setEmail(request.getEmail().trim());
        profile.setBio(request.getBio());
        profile.setTags(cleanTags(request.getTags()));
        return TutorProfileResponse.from(tutorProfileRepository.save(profile));
    }

    @Override
    @Transactional
    public TutorProfileResponse patch(Long id, TutorProfilePatchRequest request) {
        TutorProfile profile = getTutorProfile(id);
        if (request.getName() != null) profile.setName(request.getName().trim());
        if (request.getEmail() != null) {
            checkEmailAvailable(request.getEmail(), id);
            profile.setEmail(request.getEmail().trim());
        }
        if (request.getBio() != null) profile.setBio(request.getBio());
        if (request.getTags() != null) profile.setTags(cleanTags(request.getTags()));
        return TutorProfileResponse.from(tutorProfileRepository.save(profile));
    }

    @Override
    public List<TutorProfileResponse> searchByTag(String tag) {
        return tutorProfileRepository.findDistinctByTag(tag.trim()).stream().map(TutorProfileResponse::from).toList();
    }

    private TutorProfile getTutorProfile(Long id) {
        return tutorProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tutor profile", "id", id));
    }

    private void checkEmailAvailable(String email, Long currentId) {
        tutorProfileRepository.findByEmailIgnoreCase(email.trim()).ifPresent(existing -> {
            if (currentId == null || !existing.getId().equals(currentId)) {
                throw new EmailAlreadyExistsException(email);
            }
        });
    }

    private List<String> cleanTags(List<String> tags) {
        if (tags == null) return new ArrayList<>();
        return tags.stream().map(String::trim).filter(tag -> !tag.isEmpty()).distinct().toList();
    }
}