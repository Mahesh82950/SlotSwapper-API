package com.serviceHive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.serviceHive.Enum.EventStatus;
import com.serviceHive.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
	List<Event> findByOwnerId(Long userId);

	List<Event> findByOwnerIdAndStatus(Long ownerId,EventStatus status);

}
