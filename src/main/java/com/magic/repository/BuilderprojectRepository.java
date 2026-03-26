package com.magic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.magic.domain.Property.Status;
import com.magic.domain.Builderproject;



@Repository
public interface BuilderprojectRepository extends JpaRepository<Builderproject, Long> {

    List<Builderproject> findByListingType(String listingType);

    List<Builderproject> findByLocation(String location);

    List<Builderproject> findByPriceLessThanEqual(Double price);

    List<Builderproject> findByPriceBetween(Double min, Double max);
    
    List<Builderproject> findByApprovalStatus(Status status);
    
    List<Builderproject> findAllByOrderByFeaturedDescIdDesc();
    
    long countByApprovalStatus(Builderproject.Status status);

}