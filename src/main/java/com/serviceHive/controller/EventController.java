package com.serviceHive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.serviceHive.Enum.EventStatus;
import com.serviceHive.dto.EventDTO;
import com.serviceHive.entity.Event;
import com.serviceHive.entity.User;
import com.serviceHive.service.EventService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping
    public Event createEvent(@RequestBody EventDTO dto) {
        User user = getAuthenticatedUser();
        return eventService.createEvent(user.getId(), dto);
    }

    @GetMapping
    public List<Event> getMyEvents() {
        User user = getAuthenticatedUser();
        return eventService.getUserEvents(user.getId());
    }

    @PutMapping("/{id}/status")
    public Event updateStatus(@PathVariable Long id, @RequestParam EventStatus status) {
        User user = getAuthenticatedUser();
        return eventService.updateEventStatus(id, status, user.getId());
    }

    @GetMapping("/swappable")
    public List<Event> getSwappableSlots() {
        User user = getAuthenticatedUser();
        return eventService.getSwappableSlots(user.getId());
    }

    private User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return (User) auth.getPrincipal(); 
    }
}
