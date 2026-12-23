package edu.sst.peertutoringexchange.controller;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.validation.annotation.Validated;import jakarta.validation.Valid;import jakarta.validation.constraints.*;
import edu.sst.peertutoringexchange.dto.TutorProfilePageResponse;import edu.sst.peertutoringexchange.dto.profile.*;import edu.sst.peertutoringexchange.validation.TrimmedLength;
import edu.sst.peertutoringexchange.service.TutorProfileService;
@RestController @RequestMapping("/api/profiles") @Validated public class TutorProfileController {private final TutorProfileService service;public TutorProfileController(TutorProfileService s){service=s;}
@PostMapping public ResponseEntity<TutorProfileResponse> create(@Valid @RequestBody TutorProfileCreateRequest q){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(q));}
@GetMapping public ResponseEntity<TutorProfilePageResponse> findAll(@RequestParam(defaultValue="0") @Min(0) int page,@RequestParam(defaultValue="10") @Min(1) @Max(100) int size){return ResponseEntity.ok(service.findAll(page,size));}
@GetMapping("/{id}") public ResponseEntity<TutorProfileResponse> findById(@PathVariable @Positive Long id){return ResponseEntity.ok(service.findById(id));}
@PutMapping("/{id}") public ResponseEntity<TutorProfileResponse> replace(@PathVariable @Positive Long id,@Valid @RequestBody TutorProfileReplaceRequest q){return ResponseEntity.ok(service.replace(id,q));}
@PatchMapping("/{id}") public ResponseEntity<TutorProfileResponse> patch(@PathVariable @Positive Long id,@Valid @RequestBody TutorProfilePatchRequest q){return ResponseEntity.ok(service.patch(id,q));}
@GetMapping("/search") public ResponseEntity<TutorProfilePageResponse> searchByTag(@RequestParam @NotBlank @TrimmedLength(min=1,max=40,message="Tag must be 1 to 40 characters after trimming") String tag,@RequestParam(defaultValue="0") @Min(0) int page,@RequestParam(defaultValue="10") @Min(1) @Max(100) int size){return ResponseEntity.ok(service.searchByTag(tag,page,size));}}
