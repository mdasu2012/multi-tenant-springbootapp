package com.example.Multi_Tenancy_SpringbootApp.repository;

import com.example.Multi_Tenancy_SpringbootApp.model.ClaimInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<ClaimInfo, Long> {

}
