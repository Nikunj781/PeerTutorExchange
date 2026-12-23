package edu.sst.peertutoringexchange.dto;
import java.util.List;
import edu.sst.peertutoringexchange.dto.listing.TutoringOfferResponse;
import org.springframework.data.domain.Page;
public record TutoringOfferPageResponse(List<TutoringOfferResponse> content, int page, int size, long totalElements, int totalPages, boolean first, boolean last) {
 public static TutoringOfferPageResponse from(Page<TutoringOfferResponse> p) { return new TutoringOfferPageResponse(p.getContent(), p.getNumber(), p.getSize(), p.getTotalElements(), p.getTotalPages(), (p.getTotalElements() == 0 || p.isFirst()), (p.getTotalElements() == 0 || p.isLast())); }
}
