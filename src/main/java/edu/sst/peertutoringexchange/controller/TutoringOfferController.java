package edu.sst.peertutoringexchange.controller;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.validation.annotation.Validated;import jakarta.validation.Valid;import jakarta.validation.constraints.*;
import edu.sst.peertutoringexchange.dto.TutoringOfferPageResponse;import edu.sst.peertutoringexchange.dto.listing.*;import edu.sst.peertutoringexchange.validation.TrimmedLength;
import edu.sst.peertutoringexchange.service.TutoringOfferService;
@RestController @RequestMapping("/api/listings") @Validated public class TutoringOfferController {private final TutoringOfferService service;public TutoringOfferController(TutoringOfferService s){service=s;}
@PostMapping public ResponseEntity<TutoringOfferResponse> create(@Valid @RequestBody TutoringOfferCreateRequest q){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(q));}
@GetMapping public ResponseEntity<TutoringOfferPageResponse> findAll(@RequestParam(defaultValue="0") @Min(0) int page,@RequestParam(defaultValue="10") @Min(1) @Max(100) int size){return ResponseEntity.ok(service.findAll(page,size));}
@GetMapping("/{id}") public ResponseEntity<TutoringOfferResponse> findById(@PathVariable @Positive Long id){return ResponseEntity.ok(service.findById(id));}
@PutMapping("/{id}") public ResponseEntity<TutoringOfferResponse> replace(@PathVariable @Positive Long id,@Valid @RequestBody TutoringOfferReplaceRequest q){return ResponseEntity.ok(service.replace(id,q));}
@PatchMapping("/{id}") public ResponseEntity<TutoringOfferResponse> patch(@PathVariable @Positive Long id,@Valid @RequestBody TutoringOfferPatchRequest q){return ResponseEntity.ok(service.patch(id,q));}
@GetMapping("/search") public ResponseEntity<TutoringOfferPageResponse> searchByTag(@RequestParam @NotBlank @TrimmedLength(min=1,max=40,message="Tag must be 1 to 40 characters after trimming") String tag,@RequestParam(defaultValue="0") @Min(0) int page,@RequestParam(defaultValue="10") @Min(1) @Max(100) int size){return ResponseEntity.ok(service.searchByTag(tag,page,size));}
@GetMapping("/by-owner/{ownerId}") public ResponseEntity<TutoringOfferPageResponse> findByOwnerId(@PathVariable @Positive Long ownerId,@RequestParam(defaultValue="0") @Min(0) int page,@RequestParam(defaultValue="10") @Min(1) @Max(100) int size){return ResponseEntity.ok(service.findByOwnerId(ownerId,page,size));}}
