package com.localloop.service;

import com.localloop.entity.ProviderStatus;
import com.localloop.repository.CommunityRepository;
import com.localloop.repository.ListingRepository;
import com.localloop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminService {
    
    private final UserRepository userRepository;
    private final CommunityRepository communityRepository;
    private final ListingRepository listingRepository;

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalUsers", userRepository.count());
        stats.put("totalCommunities", communityRepository.count());
        stats.put("totalListings", listingRepository.count());
        stats.put("pendingProviders", userRepository.countByProviderStatus(ProviderStatus.PENDING));
        
        return stats;
    }
}