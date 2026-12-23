package edu.sst.peertutoringexchange.dto.profile;
import java.util.List;
import jakarta.validation.constraints.*;
import edu.sst.peertutoringexchange.validation.TrimmedLength;
public class TutorProfilePatchRequest {
 @TrimmedLength(min=2,max=100,message="Name must be 2 to 100 characters after trimming") private String name; private boolean nameSet;
 @Email @Size(max=254) private String email; private boolean emailSet;
 @TrimmedLength(min=5,max=1000,message="Bio must be 5 to 1000 characters after trimming") private String bio; private boolean bioSet;
 @Size(max=10) private List<@NotBlank @TrimmedLength(min=1,max=40) String> tags; private boolean tagsSet;
 public TutorProfilePatchRequest(){}
 public String getName(){return name;} public void setName(String v){nameSet=true;name=v;} public boolean isNameSet(){return nameSet;} public String getEmail(){return email;} public void setEmail(String v){emailSet=true;email=v;} public boolean isEmailSet(){return emailSet;} public String getBio(){return bio;} public void setBio(String v){bioSet=true;bio=v;} public boolean isBioSet(){return bioSet;} public List<String> getTags(){return tags;} public void setTags(List<String> v){tagsSet=true;tags=v;} public boolean isTagsSet(){return tagsSet;}
 @AssertTrue(message="name cannot be null when supplied") public boolean isNameValid(){return !nameSet || name != null;}
 @AssertTrue(message="email cannot be null when supplied") public boolean isEmailValid(){return !emailSet || email != null;}
 @AssertTrue(message="bio cannot be null when supplied") public boolean isBioValid(){return !bioSet || bio != null;}
 @AssertTrue(message="tags cannot be null when supplied") public boolean isTagsValid(){return !tagsSet || tags != null;}
}
