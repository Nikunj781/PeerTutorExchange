package edu.sst.peertutoringexchange.dto.listing;

import java.util.ArrayList;
import java.util.List;
import jakarta.validation.constraints.*;

public class TutoringOfferPatchRequest {
    @Pattern(regexp = ".*\\S.*", message = "Title must not be blank")
    private String title;
    @Pattern(regexp = ".*\\S.*", message = "Description must not be blank") @Size(max = 2000)
    private String description;
    private List<@NotBlank(message = "Tags cannot contain blank values") String> tags;
    @Positive(message = "Owner ID must be positive")
    private Long ownerId;

    public TutoringOfferPatchRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags); }

    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
