package com.example.Multi_Tenancy_SpringbootApp.services;

import com.example.Multi_Tenancy_SpringbootApp.model.ClaimInfo;
import com.example.Multi_Tenancy_SpringbootApp.repository.ClaimRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClaimService {

    private final ClaimRepository repository;

    public ClaimService(ClaimRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true, transactionManager = "tenantTransactionManager")
    public List<ClaimInfo> getClaims() {
        return repository.findAll();
    }

    @Transactional(transactionManager = "tenantTransactionManager")
    public void postClaim(ClaimInfo claimInfo) {
        repository.save(claimInfo);
    }
}
