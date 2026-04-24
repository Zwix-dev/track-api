package com.trackt.repository;

import com.trackt.entity.TrackSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.Optional;

public interface TrackScheduleRepository extends JpaRepository<TrackSchedule, Long> {
    Optional<TrackSchedule> findByTrackIdAndDayOfWeek(Long trackId, DayOfWeek dayOfWeek);
}