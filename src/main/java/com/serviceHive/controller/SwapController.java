package com.serviceHive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.serviceHive.dto.SwapRequestDTO;
import com.serviceHive.dto.SwapRequestViewDTO;
import com.serviceHive.dto.SwapResponseDTO;
import com.serviceHive.entity.SwapRequest;
import com.serviceHive.entity.User;
import com.serviceHive.service.SwapService;

@RestController
@RequestMapping("/swap")
public class SwapController {

    @Autowired
    private SwapService swapService;

    @PostMapping("/request")
    public SwapRequest createSwap(@RequestBody SwapRequestDTO dto) {
        User user = getAuthenticatedUser();
        return swapService.createSwapRequest(user.getId(), dto);
    }

    @PostMapping("/response/{requestId}")
    public SwapRequest respondToSwap(@PathVariable Long requestId, @RequestBody SwapResponseDTO responseDTO) {
        User user = getAuthenticatedUser();
        return swapService.respondToSwap(user.getId(), requestId, responseDTO);
    }

    @GetMapping("/incoming/view")
    public List<SwapRequestViewDTO> getIncomingView() {
        User user = getAuthenticatedUser();
        return swapService.getIncomingRequestViews(user.getId());
    }

    @GetMapping("/outgoing/view")
    public List<SwapRequestViewDTO> getOutgoingView() {
        User user = getAuthenticatedUser();
        return swapService.getOutgoingRequestViews(user.getId());
    }


    private User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return (User) auth.getPrincipal(); 
    }
}
