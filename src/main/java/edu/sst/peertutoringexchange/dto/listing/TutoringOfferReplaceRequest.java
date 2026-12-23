package edu.sst.peertutoringexchange.dto.listing;

import java.util.ArrayList;
import java.util.List;
import jakarta.validation.constraints.*;
import edu.sst.peertutoringexchange.validation.TrimmedLength;

public class TutoringOfferReplaceRequest {
    @NotBlank(message="Title is required") @TrimmedLength(min=2,max=100,message="Title must be 2 to 100 characters after trimming")
    private String title;
    @NotBlank(message="Description is required") @TrimmedLength(min=5,max=1000,message="Description must be 5 to 1000 characters after trimming")
    private String description;
    @NotNull(message="Tags are required") @Size(max=10,message="At most 10 tags are allowed")
    private List<@NotBlank(message="Tags cannot contain blank values") @TrimmedLength(min=1,max=40,message="Tag must be 1 to 40 characters after trimming") String> tags;
    @NotNull(message = "Owner ID is required") @Positive(message = "Owner ID must be positive")
    private Long ownerId;

    public TutoringOfferReplaceRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags == null ? null : new ArrayList<>(tags); }

    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
