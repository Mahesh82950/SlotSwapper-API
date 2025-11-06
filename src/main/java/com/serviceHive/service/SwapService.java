package com.serviceHive.service;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.serviceHive.Enum.EventStatus;
import com.serviceHive.Enum.RequestStatus;
import com.serviceHive.dto.SwapRequestDTO;
import com.serviceHive.dto.SwapRequestViewDTO;
import com.serviceHive.dto.SwapResponseDTO;
import com.serviceHive.entity.Event;
import com.serviceHive.entity.SwapRequest;
import com.serviceHive.entity.User;
import com.serviceHive.repository.EventRepository;
import com.serviceHive.repository.SwapRequestRepository;
import com.serviceHive.repository.UserRepository;

@Service
public class SwapService {

    @Autowired
    private SwapRequestRepository swapRequestRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    public SwapRequest createSwapRequest(Long requesterId, SwapRequestDTO dto) {
        Event mySlot = eventRepository.findById(dto.getMySlotId()).orElseThrow();
        Event theirSlot = eventRepository.findById(dto.getTheirSlotId()).orElseThrow();

        if (!mySlot.getOwner().getId().equals(requesterId)) {
            throw new RuntimeException("Unauthorized");
        }

        if (mySlot.getStatus() != EventStatus.SWAPPABLE || theirSlot.getStatus() != EventStatus.SWAPPABLE) {
            throw new RuntimeException("Slots must be swappable");
        }

        SwapRequest request = new SwapRequest();
        request.setMySlot(mySlot);
        request.setTheirSlot(theirSlot);
        request.setRequester(mySlot.getOwner());
        request.setReceiver(theirSlot.getOwner());
        request.setStatus(RequestStatus.PENDING);
        request.setCreatedAt(LocalDateTime.now());

        mySlot.setStatus(EventStatus.SWAP_PENDING);
        theirSlot.setStatus(EventStatus.SWAP_PENDING);
        eventRepository.save(mySlot);
        eventRepository.save(theirSlot);

        return swapRequestRepository.save(request);
    }

    public SwapRequest respondToSwap(Long receiverId, Long requestId, SwapResponseDTO responseDTO) {
        SwapRequest request = swapRequestRepository.findById(requestId).orElseThrow();

        if (!request.getReceiver().getId().equals(receiverId)) {
            throw new RuntimeException("Unauthorized");
        }

        Event mySlot = request.getMySlot();
        Event theirSlot = request.getTheirSlot();

        if (responseDTO.isAccepted()) {
            request.setStatus(RequestStatus.ACCEPTED);

            User temp = mySlot.getOwner();
            mySlot.setOwner(theirSlot.getOwner());
            theirSlot.setOwner(temp);

            mySlot.setStatus(EventStatus.BUSY);
            theirSlot.setStatus(EventStatus.BUSY);
        } else {
            request.setStatus(RequestStatus.REJECTED);
            mySlot.setStatus(EventStatus.SWAPPABLE);
            theirSlot.setStatus(EventStatus.SWAPPABLE);
        }

        eventRepository.save(mySlot);
        eventRepository.save(theirSlot);
        return swapRequestRepository.save(request);
    }

    public List<SwapRequest> getIncomingRequests(Long userId) {
        return swapRequestRepository.findByReceiverId(userId);
    }

    public List<SwapRequest> getOutgoingRequests(Long userId) {
        return swapRequestRepository.findByRequesterId(userId);
    }
    
    public List<SwapRequestViewDTO> getIncomingRequestViews(Long userId) {
        List<SwapRequest> requests = getIncomingRequests(userId);
        return mapToViewDTOs(requests);
    }

    public List<SwapRequestViewDTO> getOutgoingRequestViews(Long userId) {
        List<SwapRequest> requests = getOutgoingRequests(userId);
        return mapToViewDTOs(requests);
    }

    private List<SwapRequestViewDTO> mapToViewDTOs(List<SwapRequest> requests) {
        return requests.stream().map(req -> new SwapRequestViewDTO(
            req.getId(),
            req.getRequester().getName(),
            req.getReceiver().getName(),
            req.getMySlot().getTitle(),
            req.getTheirSlot().getTitle(),
            req.getStatus().name(),
            req.getCreatedAt()
        )).toList();
    }

}
