package com.experttalk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.experttalk.entity.ExpertPackage;
import com.experttalk.entity.ExpertProfile;

@Repository
public interface ExpertPackageRepository extends JpaRepository<ExpertPackage, Long> {

    List<ExpertPackage> findByExpertProfile(ExpertProfile expertProfile);

    List<ExpertPackage> findByExpertProfileAndActiveTrue(ExpertProfile expertProfile);
}
