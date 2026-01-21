package in.amit.fitness.controller;


import in.amit.fitness.Model.Activity;
import in.amit.fitness.Model.User;
import in.amit.fitness.dto.ActivityRequest;
import in.amit.fitness.dto.ActivityResponse;
import in.amit.fitness.services.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivityController {
    private final ActivityService activityService;
    User user ;
    @PostMapping("/track")
    public ResponseEntity<ActivityResponse>TrackActivity(@RequestBody ActivityRequest activityRequest ){
        return ResponseEntity.ok(activityService.TrackActivity(activityRequest)) ;
    }


    @GetMapping()
    public ResponseEntity<List<ActivityResponse>> getAllUserActivities(@RequestHeader(value = "x-user-id") String UserId ){

        return ResponseEntity.ok(activityService.getAllUserActivities(UserId));
    }

}
