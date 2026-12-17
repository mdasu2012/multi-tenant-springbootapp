package com.example.Multi_Tenancy_SpringbootApp.controller;

import com.example.Multi_Tenancy_SpringbootApp.model.ClaimInfo;
import com.example.Multi_Tenancy_SpringbootApp.services.ClaimService;
import lombok.val;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/claim")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @GetMapping
    public List<ClaimInfo> getClaims() {
        return claimService.getClaims();
    }
    @PostMapping(value = "/add")
    public void postClaim(@RequestBody ClaimInfo claimInfo) {
         claimService.postClaim(claimInfo);
    }


}
