package edu.sst.peertutoringexchange.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.sst.peertutoringexchange.dto.listing.*;
import edu.sst.peertutoringexchange.service.TutoringOfferService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/listings")
public class TutoringOfferController {
    private final TutoringOfferService tutoringOfferService;

    public TutoringOfferController(TutoringOfferService tutoringOfferService) {
        this.tutoringOfferService = tutoringOfferService;
    }

    @PostMapping
    public ResponseEntity<TutoringOfferResponse> create(@Valid @RequestBody TutoringOfferCreateRequest request) {
        TutoringOfferResponse response = tutoringOfferService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TutoringOfferResponse>> findAll() {
        return ResponseEntity.ok(tutoringOfferService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TutoringOfferResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(tutoringOfferService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TutoringOfferResponse> replace(@PathVariable Long id,
            @Valid @RequestBody TutoringOfferReplaceRequest request) {
        return ResponseEntity.ok(tutoringOfferService.replace(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TutoringOfferResponse> patch(@PathVariable Long id,
            @Valid @RequestBody TutoringOfferPatchRequest request) {
        return ResponseEntity.ok(tutoringOfferService.patch(id, request));
    }

    @GetMapping("/search")
    public ResponseEntity<List<TutoringOfferResponse>> searchByTag(@RequestParam String tag) {
        return ResponseEntity.ok(tutoringOfferService.searchByTag(tag));
    }

    @GetMapping("/by-owner/{ownerId}")
    public ResponseEntity<List<TutoringOfferResponse>> findByOwnerId(@PathVariable Long ownerId) {
        return ResponseEntity.ok(tutoringOfferService.findByOwnerId(ownerId));
    }
}