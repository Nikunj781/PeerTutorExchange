package edu.sst.peertutoringexchange.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import edu.sst.peertutoringexchange.entity.TutoringOffer;

@Repository
public interface TutoringOfferRepository extends JpaRepository<TutoringOffer, Long> {
    @Query("SELECT DISTINCT o FROM TutoringOffer o JOIN o.tags tag WHERE LOWER(tag) = LOWER(:tag)")
    List<TutoringOffer> findDistinctByTag(@Param("tag") String tag);

    List<TutoringOffer> findByOwner_Id(Long ownerId);
}