package edu.sst.peertutoringexchange.dto.profile;

import java.util.ArrayList;
import java.util.List;
import jakarta.validation.constraints.*;
import edu.sst.peertutoringexchange.validation.TrimmedLength;

public class TutorProfileReplaceRequest {
    @NotBlank(message="Name is required") @TrimmedLength(min=2,max=100,message="Name must be 2 to 100 characters after trimming")
    private String name;
    @NotBlank(message="Email is required") @Email(message="Email must be valid") @Size(max=254,message="Email must not exceed 254 characters")
    private String email;
    @NotBlank(message="Bio is required") @TrimmedLength(min=5,max=1000,message="Bio must be 5 to 1000 characters after trimming")
    private String bio;
    @NotNull(message="Tags are required") @Size(max=10,message="At most 10 tags are allowed")
    private List<@NotBlank(message="Tags cannot contain blank values") @TrimmedLength(min=1,max=40,message="Tag must be 1 to 40 characters after trimming") String> tags;

    public TutorProfileReplaceRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags == null ? null : new ArrayList<>(tags); }
}
