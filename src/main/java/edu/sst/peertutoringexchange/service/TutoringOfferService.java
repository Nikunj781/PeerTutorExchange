package edu.sst.peertutoringexchange.service;

import java.util.List;
import edu.sst.peertutoringexchange.dto.listing.*;

public interface TutoringOfferService {
    TutoringOfferResponse create(TutoringOfferCreateRequest request);
    List<TutoringOfferResponse> findAll();
    TutoringOfferResponse findById(Long id);
    TutoringOfferResponse replace(Long id, TutoringOfferReplaceRequest request);
    TutoringOfferResponse patch(Long id, TutoringOfferPatchRequest request);
    List<TutoringOfferResponse> searchByTag(String tag);
    List<TutoringOfferResponse> findByOwnerId(Long ownerId);
}