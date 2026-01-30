package com.experttalk.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.experttalk.entity.Rating;
import com.experttalk.entity.Session;

public interface RatingRepository extends JpaRepository<Rating, Long> {

    boolean existsBySession(Session session);

    Optional<Rating> findBySession(Session session);
    
    @Query("""
            SELECT AVG(r.rating)
            FROM Rating r
            WHERE r.expert.id = :expertId
        """)
        Double getAverageRating(@Param("expertId") Long expertId);

        @Query("""
            SELECT COUNT(r)
            FROM Rating r
            WHERE r.expert.id = :expertId
        """)
        long getTotalRatings(@Param("expertId") Long expertId);
        
        @Query("SELECT COALESCE(AVG(r.rating), 0) FROM Rating r")
        Double getPlatformAverageRating();

}
