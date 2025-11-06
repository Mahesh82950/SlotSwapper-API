package com.serviceHive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.serviceHive.entity.SwapRequest;

public interface SwapRequestRepository extends JpaRepository<SwapRequest, Long> {
    List<SwapRequest> findByReceiverId(Long userId);
    List<SwapRequest> findByRequesterId(Long userId);
}
