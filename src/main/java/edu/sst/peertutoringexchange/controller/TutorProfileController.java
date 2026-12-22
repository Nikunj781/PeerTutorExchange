package edu.sst.peertutoringexchange.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.sst.peertutoringexchange.dto.profile.*;
import edu.sst.peertutoringexchange.service.TutorProfileService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/profiles")
public class TutorProfileController {
    private final TutorProfileService tutorProfileService;

    public TutorProfileController(TutorProfileService tutorProfileService) {
        this.tutorProfileService = tutorProfileService;
    }

    @PostMapping
    public ResponseEntity<TutorProfileResponse> create(@Valid @RequestBody TutorProfileCreateRequest request) {
        TutorProfileResponse response = tutorProfileService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TutorProfileResponse>> findAll() {
        return ResponseEntity.ok(tutorProfileService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TutorProfileResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(tutorProfileService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TutorProfileResponse> replace(@PathVariable Long id,
            @Valid @RequestBody TutorProfileReplaceRequest request) {
        return ResponseEntity.ok(tutorProfileService.replace(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TutorProfileResponse> patch(@PathVariable Long id,
            @Valid @RequestBody TutorProfilePatchRequest request) {
        return ResponseEntity.ok(tutorProfileService.patch(id, request));
    }

    @GetMapping("/search")
    public ResponseEntity<List<TutorProfileResponse>> searchByTag(@RequestParam String tag) {
        return ResponseEntity.ok(tutorProfileService.searchByTag(tag));
    }
}