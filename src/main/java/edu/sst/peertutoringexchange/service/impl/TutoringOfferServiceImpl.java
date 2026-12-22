package edu.sst.peertutoringexchange.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import edu.sst.peertutoringexchange.dto.listing.*;
import edu.sst.peertutoringexchange.exception.ResourceNotFoundException;
import edu.sst.peertutoringexchange.entity.TutorProfile;
import edu.sst.peertutoringexchange.entity.TutoringOffer;
import edu.sst.peertutoringexchange.repository.TutorProfileRepository;
import edu.sst.peertutoringexchange.repository.TutoringOfferRepository;
import edu.sst.peertutoringexchange.service.TutoringOfferService;

@Service
@Transactional(readOnly = true)
public class TutoringOfferServiceImpl implements TutoringOfferService {
    private final TutoringOfferRepository tutoringOfferRepository;
    private final TutorProfileRepository tutorProfileRepository;

    public TutoringOfferServiceImpl(TutoringOfferRepository tutoringOfferRepository, TutorProfileRepository tutorProfileRepository) {
        this.tutoringOfferRepository = tutoringOfferRepository;
        this.tutorProfileRepository = tutorProfileRepository;
    }

    @Override
    @Transactional
    public TutoringOfferResponse create(TutoringOfferCreateRequest request) {
        TutoringOffer offer = new TutoringOffer();
        offer.setTitle(request.getTitle().trim());
        offer.setDescription(request.getDescription().trim());
        offer.setTags(cleanTags(request.getTags()));
        offer.setOwner(getOwner(request.getOwnerId()));
        return TutoringOfferResponse.from(tutoringOfferRepository.save(offer));
    }

    @Override
    public List<TutoringOfferResponse> findAll() {
        return tutoringOfferRepository.findAll().stream().map(TutoringOfferResponse::from).toList();
    }

    @Override
    public TutoringOfferResponse findById(Long id) {
        return TutoringOfferResponse.from(getTutoringOffer(id));
    }

    @Override
    @Transactional
    public TutoringOfferResponse replace(Long id, TutoringOfferReplaceRequest request) {
        TutoringOffer offer = getTutoringOffer(id);
        offer.setTitle(request.getTitle().trim());
        offer.setDescription(request.getDescription().trim());
        offer.setTags(cleanTags(request.getTags()));
        offer.setOwner(getOwner(request.getOwnerId()));
        return TutoringOfferResponse.from(tutoringOfferRepository.save(offer));
    }

    @Override
    @Transactional
    public TutoringOfferResponse patch(Long id, TutoringOfferPatchRequest request) {
        TutoringOffer offer = getTutoringOffer(id);
        if (request.getTitle() != null) offer.setTitle(request.getTitle().trim());
        if (request.getDescription() != null) offer.setDescription(request.getDescription().trim());
        if (request.getTags() != null) offer.setTags(cleanTags(request.getTags()));
        if (request.getOwnerId() != null) offer.setOwner(getOwner(request.getOwnerId()));
        return TutoringOfferResponse.from(tutoringOfferRepository.save(offer));
    }

    @Override
    public List<TutoringOfferResponse> searchByTag(String tag) {
        return tutoringOfferRepository.findDistinctByTag(tag.trim()).stream().map(TutoringOfferResponse::from).toList();
    }

    @Override
    public List<TutoringOfferResponse> findByOwnerId(Long ownerId) {
        getOwner(ownerId);
        return tutoringOfferRepository.findByOwner_Id(ownerId).stream().map(TutoringOfferResponse::from).toList();
    }

    private TutoringOffer getTutoringOffer(Long id) {
        return tutoringOfferRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tutoring offer", "id", id));
    }

    private TutorProfile getOwner(Long ownerId) {
        return tutorProfileRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Tutor profile", "id", ownerId));
    }

    private List<String> cleanTags(List<String> tags) {
        if (tags == null) return new ArrayList<>();
        return tags.stream().map(String::trim).filter(tag -> !tag.isEmpty()).distinct().toList();
    }
}