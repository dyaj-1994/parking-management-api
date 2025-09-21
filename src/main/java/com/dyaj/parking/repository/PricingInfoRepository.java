package com.dyaj.parking.repository;

import com.dyaj.parking.entity.PricingIdentifier;
import com.dyaj.parking.entity.PricingInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PricingInfoRepository extends JpaRepository<PricingInfo, PricingIdentifier> {
}
