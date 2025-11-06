package com.serviceHive.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.serviceHive.Enum.EventStatus;
import com.serviceHive.dto.EventDTO;
import com.serviceHive.entity.Event;
import com.serviceHive.entity.User;
import com.serviceHive.repository.EventRepository;
import com.serviceHive.repository.UserRepository;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    public Event createEvent(Long userId, EventDTO dto) {
        User user = userRepository.findById(userId).orElseThrow();
        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setStartTime(dto.getStartTime());
        event.setEndTime(dto.getEndTime());
        event.setStatus(EventStatus.BUSY);
        event.setOwner(user);
        return eventRepository.save(event);
    }

    public List<Event> getUserEvents(Long userId) {
        return eventRepository.findByOwnerId(userId);
    }

    public Event updateEventStatus(Long eventId, EventStatus status, Long userId) {
        Event event = eventRepository.findById(eventId).orElseThrow();
        if (!event.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }
        event.setStatus(status);
        return eventRepository.save(event);
    }

    public List<Event> getSwappableSlots(Long userId) {
        return eventRepository.findByOwnerIdAndStatus(userId,EventStatus.SWAPPABLE);
    }
}
