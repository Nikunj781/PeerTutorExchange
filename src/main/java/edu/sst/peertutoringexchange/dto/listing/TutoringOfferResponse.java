package edu.sst.peertutoringexchange.dto.listing;

import java.util.ArrayList;
import java.util.List;

import edu.sst.peertutoringexchange.entity.TutoringOffer;

public class TutoringOfferResponse {
    private Long id;
    private String title;
    private String description;
    private List<String> tags;
    private Long ownerId;

    public TutoringOfferResponse() {}

    public static TutoringOfferResponse from(TutoringOffer entity) {
        TutoringOfferResponse response = new TutoringOfferResponse();
        response.id = entity.getId();
        response.title = entity.getTitle();
        response.description = entity.getDescription();
        response.tags = entity.getTags();
        response.ownerId = entity.getOwner().getId();
        return response;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags); }

    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
