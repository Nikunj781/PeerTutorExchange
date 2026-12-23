package edu.sst.peertutoringexchange.service;
import edu.sst.peertutoringexchange.dto.TutorProfilePageResponse;
import edu.sst.peertutoringexchange.dto.profile.*;
public interface TutorProfileService {
 TutorProfileResponse create(TutorProfileCreateRequest request); TutorProfilePageResponse findAll(int page,int size); TutorProfileResponse findById(Long id); TutorProfileResponse replace(Long id,TutorProfileReplaceRequest request); TutorProfileResponse patch(Long id,TutorProfilePatchRequest request); TutorProfilePageResponse searchByTag(String tag,int page,int size);
}
