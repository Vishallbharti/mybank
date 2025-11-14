package com.mybank.userservice.service;

import com.mybank.userservice.entity.KycDocument;
import com.mybank.userservice.repository.KycRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KycService {

    private final KycRepository kycRepository;

    // Upload KYC metadata
    public KycDocument uploadKyc(KycDocument kycDocument) {
        kycDocument.setStatus("PENDING");
        return kycRepository.save(kycDocument);
    }

    // Fetch all KYC documents for a user
    public List<KycDocument> getKycByUserId(Long userId) {
        return kycRepository.findByUserId(userId);
    }
}
