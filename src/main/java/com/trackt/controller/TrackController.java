package com.trackt.controller;

import com.trackt.entity.TrackEntity;
import com.trackt.repository.TrackRepository;
import com.trackt.service.TrackService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("/tracks")
@RequiredArgsConstructor
public class TrackController {

    private final TrackService trackService;

    @GetMapping
    public List<TrackEntity> getAllTracks() {
        return trackService.getTracks();
    }

    @GetMapping("/{id}/status")
    public boolean isTrackOpened(@PathVariable Long id) {
        return trackService.isTrackOpen(id);
    }


}
