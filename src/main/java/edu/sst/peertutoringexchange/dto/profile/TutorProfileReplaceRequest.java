package edu.sst.peertutoringexchange.dto.profile;

import java.util.ArrayList;
import java.util.List;
import jakarta.validation.constraints.*;

public class TutorProfileReplaceRequest {
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Email is required") @Email(message = "Email must be valid")
    private String email;
    @Size(max = 2000, message = "Bio must not exceed 2000 characters")
    private String bio;
    private List<@NotBlank(message = "Tags cannot contain blank values") String> tags;

    public TutorProfileReplaceRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags); }
}
