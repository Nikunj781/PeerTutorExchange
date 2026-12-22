package edu.sst.peertutoringexchange.service;

import java.util.List;
import edu.sst.peertutoringexchange.dto.profile.*;

public interface TutorProfileService {
    TutorProfileResponse create(TutorProfileCreateRequest request);
    List<TutorProfileResponse> findAll();
    TutorProfileResponse findById(Long id);
    TutorProfileResponse replace(Long id, TutorProfileReplaceRequest request);
    TutorProfileResponse patch(Long id, TutorProfilePatchRequest request);
    List<TutorProfileResponse> searchByTag(String tag);
}