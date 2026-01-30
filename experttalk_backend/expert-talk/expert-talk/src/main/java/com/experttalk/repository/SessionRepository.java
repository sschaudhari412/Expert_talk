package com.experttalk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;



import com.experttalk.entity.Session;
import com.experttalk.enums.SessionStatus;

public interface SessionRepository extends JpaRepository<Session, Long> {

    List<Session> findByUserId(Long userId);

    List<Session> findByExpertId(Long expertId);

    List<Session> findByStatus(SessionStatus status);
    
    @Query("""
    	    SELECT COUNT(s)
    	    FROM Session s
    	    WHERE s.expert.id = :expertId
    	      AND s.status = :status
    	""")
    	long countByExpertAndStatus(
    	        @Param("expertId") Long expertId,
    	        @Param("status") SessionStatus status
    	);
    
    long countByStatus(SessionStatus status);

    @Query("SELECT COALESCE(SUM(s.price), 0) FROM Session s WHERE s.status = 'COMPLETED'")
    Double getTotalRevenue();

    
    
}
