package edu.sst.peertutoringexchange.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import edu.sst.peertutoringexchange.entity.TutoringOffer;
public interface TutoringOfferRepository extends JpaRepository<TutoringOffer, Long> {
 @Query(value="SELECT DISTINCT o FROM TutoringOffer o JOIN o.tags tag WHERE LOWER(tag) = LOWER(:tag)", countQuery="SELECT COUNT(DISTINCT o) FROM TutoringOffer o JOIN o.tags tag WHERE LOWER(tag) = LOWER(:tag)")
 Page<TutoringOffer> findDistinctByTag(@Param("tag") String tag, Pageable pageable);
 Page<TutoringOffer> findByOwner_Id(Long ownerId, Pageable pageable);
}
