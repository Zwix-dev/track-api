package com.trackt.repository;

import com.trackt.entity.TrackEntity;
import com.trackt.entity.TrackSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.Optional;

public interface TrackRepository extends JpaRepository<TrackEntity, Long> {

}
