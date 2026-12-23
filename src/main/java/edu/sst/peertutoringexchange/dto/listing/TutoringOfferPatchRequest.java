package edu.sst.peertutoringexchange.dto.listing;
import java.util.List;
import jakarta.validation.constraints.*;
import edu.sst.peertutoringexchange.validation.TrimmedLength;
public class TutoringOfferPatchRequest {
 @TrimmedLength(min=2,max=100,message="Title must be 2 to 100 characters after trimming") private String title; private boolean titleSet;
 @TrimmedLength(min=5,max=1000,message="Description must be 5 to 1000 characters after trimming") private String description; private boolean descriptionSet;
 @Size(max=10) private List<@NotBlank @TrimmedLength(min=1,max=40) String> tags; private boolean tagsSet;
 @Positive private Long ownerId; private boolean ownerIdSet;
 public TutoringOfferPatchRequest(){}
 public String getTitle(){return title;} public void setTitle(String v){titleSet=true;title=v;} public boolean isTitleSet(){return titleSet;} public String getDescription(){return description;} public void setDescription(String v){descriptionSet=true;description=v;} public boolean isDescriptionSet(){return descriptionSet;} public List<String> getTags(){return tags;} public void setTags(List<String> v){tagsSet=true;tags=v;} public boolean isTagsSet(){return tagsSet;} public Long getOwnerId(){return ownerId;} public void setOwnerId(Long v){ownerIdSet=true;ownerId=v;} public boolean isOwnerIdSet(){return ownerIdSet;}
 @AssertTrue(message="title cannot be null when supplied") public boolean isTitleValid(){return !titleSet || title != null;}
 @AssertTrue(message="description cannot be null when supplied") public boolean isDescriptionValid(){return !descriptionSet || description != null;}
 @AssertTrue(message="tags cannot be null when supplied") public boolean isTagsValid(){return !tagsSet || tags != null;}
 @AssertTrue(message="ownerId cannot be null when supplied") public boolean isOwnerIdValid(){return !ownerIdSet || ownerId != null;}
}
