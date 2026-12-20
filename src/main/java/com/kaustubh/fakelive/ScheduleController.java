package com.kaustubh.fakelive;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins = "*")
@RestController
public class ScheduleController {


    private final PlaylistService playlistService ;

    // injected the playlist service  here
    public ScheduleController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }


    // This is a new method i just created as an entry point of the http request inside that i called the original
    // get playlist that i doing all the calculations and reutrning the JSON.
    @GetMapping("/playlist")
    public List<PlaylistItem> getPlaylist(@RequestParam boolean ads) {
        return playlistService.getPlaylist(ads);
    }
    @GetMapping("/now")
    public NowResponse getNow(@RequestParam boolean ads) {
        return playlistService.getNow(ads);
    }

    @GetMapping("/movies")
    public List<PlaylistItem> getAllMovies() {
        return playlistService.getAllMovies();
    }

    @GetMapping("/movies/{id}/play")
    public PlaybackPlan getPlaybackPlan(
            @PathVariable int id,
            @RequestParam(defaultValue = "true") boolean ads) {
        return playlistService.getPlaybackPlan(id, ads);
    }


}
