package edu.sst.peertutoringexchange.dto;
import java.util.List;
import edu.sst.peertutoringexchange.dto.profile.TutorProfileResponse;
import org.springframework.data.domain.Page;
public record TutorProfilePageResponse(List<TutorProfileResponse> content, int page, int size, long totalElements, int totalPages, boolean first, boolean last) {
 public static TutorProfilePageResponse from(Page<TutorProfileResponse> p) { return new TutorProfilePageResponse(p.getContent(), p.getNumber(), p.getSize(), p.getTotalElements(), p.getTotalPages(), (p.getTotalElements() == 0 || p.isFirst()), (p.getTotalElements() == 0 || p.isLast())); }
}
