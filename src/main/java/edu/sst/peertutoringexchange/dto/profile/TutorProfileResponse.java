package edu.sst.peertutoringexchange.dto.profile;

import java.util.ArrayList;
import java.util.List;

import edu.sst.peertutoringexchange.entity.TutorProfile;

public class TutorProfileResponse {
    private Long id;
    private String name;
    private String email;
    private String bio;
    private List<String> tags;

    public TutorProfileResponse() {}

    public static TutorProfileResponse from(TutorProfile entity) {
        TutorProfileResponse response = new TutorProfileResponse();
        response.id = entity.getId();
        response.name = entity.getName();
        response.email = entity.getEmail();
        response.bio = entity.getBio();
        response.tags = entity.getTags();
        return response;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags); }
}
