package edu.sst.peertutoringexchange.service.impl;
import java.util.*; import org.springframework.data.domain.*; import org.springframework.dao.DataIntegrityViolationException; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import edu.sst.peertutoringexchange.dto.TutorProfilePageResponse; import edu.sst.peertutoringexchange.dto.profile.*; import edu.sst.peertutoringexchange.entity.TutorProfile; import edu.sst.peertutoringexchange.exception.*; import edu.sst.peertutoringexchange.repository.TutorProfileRepository; import edu.sst.peertutoringexchange.service.TutorProfileService;
@Service @Transactional(readOnly=true) public class TutorProfileServiceImpl implements TutorProfileService {
 private final TutorProfileRepository repo; public TutorProfileServiceImpl(TutorProfileRepository repo){this.repo=repo;}
 @Transactional public TutorProfileResponse create(TutorProfileCreateRequest q){checkEmail(q.getEmail(),null);TutorProfile x=new TutorProfile();x.setName(q.getName().trim());x.setEmail(q.getEmail().trim().toLowerCase(Locale.ROOT));x.setBio(q.getBio().trim());x.setTags(clean(q.getTags()));return save(x);}
 public TutorProfilePageResponse findAll(int p,int s){return page(repo.findAll(pageable(p,s)));} public TutorProfileResponse findById(Long id){return TutorProfileResponse.from(get(id));}
 @Transactional public TutorProfileResponse replace(Long id,TutorProfileReplaceRequest q){TutorProfile x=get(id);checkEmail(q.getEmail(),id);x.setName(q.getName().trim());x.setEmail(q.getEmail().trim().toLowerCase(Locale.ROOT));x.setBio(q.getBio().trim());x.setTags(clean(q.getTags()));return save(x);}
 @Transactional public TutorProfileResponse patch(Long id,TutorProfilePatchRequest q){TutorProfile x=get(id);if(q.getName()!=null)x.setName(q.getName().trim());if(q.getEmail()!=null){checkEmail(q.getEmail(),id);x.setEmail(q.getEmail().trim().toLowerCase(Locale.ROOT));}if(q.getBio()!=null)x.setBio(q.getBio().trim());if(q.getTags()!=null)x.setTags(clean(q.getTags()));return save(x);}
 public TutorProfilePageResponse searchByTag(String tag,int p,int s){return page(repo.findDistinctByTag(tag.trim(),pageable(p,s)));}
 private TutorProfilePageResponse page(Page<TutorProfile> x){return TutorProfilePageResponse.from(x.map(TutorProfileResponse::from));} private Pageable pageable(int p,int s){return PageRequest.of(p,s,Sort.by(Sort.Direction.ASC,"id"));}
 private TutorProfile get(Long id){return repo.findById(id).orElseThrow(()->new TutorProfileNotFoundException("Tutor profile not found with id: "+id));}
 private void checkEmail(String email,Long id){repo.findByEmailIgnoreCase(email.trim()).ifPresent(x->{if(id==null||!x.getId().equals(id))throw new DuplicateTutorProfileEmailException("A tutor profile already exists with email: "+email);});}
 private TutorProfileResponse save(TutorProfile x){try{return TutorProfileResponse.from(repo.saveAndFlush(x));}catch(DataIntegrityViolationException e){throw new DuplicateTutorProfileEmailException("A tutor profile already exists with email: "+x.getEmail());}}
 private List<String> clean(List<String> x){return x.stream().map(String::trim).distinct().toList();}
}
