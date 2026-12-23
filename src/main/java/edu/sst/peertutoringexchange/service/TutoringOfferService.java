package edu.sst.peertutoringexchange.service;
import edu.sst.peertutoringexchange.dto.TutoringOfferPageResponse;
import edu.sst.peertutoringexchange.dto.listing.*;
public interface TutoringOfferService {
 TutoringOfferResponse create(TutoringOfferCreateRequest request); TutoringOfferPageResponse findAll(int page,int size); TutoringOfferResponse findById(Long id); TutoringOfferResponse replace(Long id,TutoringOfferReplaceRequest request); TutoringOfferResponse patch(Long id,TutoringOfferPatchRequest request); TutoringOfferPageResponse searchByTag(String tag,int page,int size); TutoringOfferPageResponse findByOwnerId(Long ownerId,int page,int size);
}
