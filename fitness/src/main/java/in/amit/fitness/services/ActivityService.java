package in.amit.fitness.services;

import in.amit.fitness.Model.Activity;
import in.amit.fitness.Model.Recommendation;
import in.amit.fitness.Model.User;
import in.amit.fitness.dto.ActivityRequest;
import in.amit.fitness.dto.ActivityResponse;
import in.amit.fitness.repository.ActivityRepository;
import in.amit.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;

    // user bhi reweust me ja rha to use repositry se search krna pdega
    private final UserRepository userRepository;

    public ActivityResponse TrackActivity(ActivityRequest activityRequest){
                User user = userRepository.findById(activityRequest.getUserId()).orElseThrow(()->new RuntimeException("User not found"));
        Activity activity = Activity.builder()
                .user(user)
                .type(activityRequest.getType())
                .calories(activityRequest.getCalories())
                .Duration(activityRequest.getDuration())
                .startTime(activityRequest.getStartTime())
                .additionalList(activityRequest.getAdditionalList())
                .build();


    Activity savedActivity =     activityRepository.save(activity) ;

    return mapToResponseActivity(savedActivity);
    }

    private ActivityResponse mapToResponseActivity(Activity savedActivity) {
        ActivityResponse response = new ActivityResponse() ;
        response.setId(savedActivity.getId()) ;
        response.setUserId(savedActivity.getUser().getId());
        response.setType(savedActivity.getType());
        response.setCalories(savedActivity.getCalories());
        response.setDuration(savedActivity.getDuration());
        response.setStartTime(savedActivity.getStartTime());
        response.setAdditionalList(savedActivity.getAdditionalList());
        response.setCreatedAt(savedActivity.getCreatedAt());
        response.setUpdatedAt(savedActivity.getUpdatedAt());
        return response ;
    }

    public List<ActivityResponse> getAllUserActivities(String userId) {
        List<Activity> userActivities = activityRepository.FindByUserId(userId) ;
        return userActivities.stream()
                .map(this::mapToResponseActivity)
                .collect(Collectors.toList());
    }
}
