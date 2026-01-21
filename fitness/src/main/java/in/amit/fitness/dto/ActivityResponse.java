package in.amit.fitness.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import in.amit.fitness.Model.ActivityType;
import in.amit.fitness.Model.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityResponse {


    private String id;
    private String userId ;
    private Integer duration ;
    private ActivityType type  ;
    private Map<String,Object> additionalList ;
    private Integer calories;
    private LocalDateTime startTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
