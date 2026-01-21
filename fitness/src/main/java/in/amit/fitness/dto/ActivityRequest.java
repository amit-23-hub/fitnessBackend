package in.amit.fitness.dto;

import in.amit.fitness.Model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityRequest {

    private String userId ;
    private Integer duration ;
    private ActivityType type  ;
    private Map<String,Object> additionalList ;
    private Integer calories;
    private LocalDateTime startTime;

}
