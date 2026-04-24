package com.trackt.service;


import com.trackt.entity.TrackEntity;
import com.trackt.repository.TrackRepository;
import com.trackt.repository.TrackScheduleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TrackService {

    private final TrackRepository trackRepository;
    private final TrackScheduleRepository trackScheduleRepository;


    public List<TrackEntity> getTracks() {
        return trackRepository.findAll();
    }

    public boolean isTrackOpen(Long trackId) {
        DayOfWeek today = LocalDate.now().getDayOfWeek();
        LocalTime now = LocalTime.now();

        return trackScheduleRepository
                .findByTrackIdAndDayOfWeek(trackId, today)
                .map(s -> now.isAfter(s.getOpeningTime()) && now.isBefore(s.getClosingTime()))
                .orElse(false);
    }
}
