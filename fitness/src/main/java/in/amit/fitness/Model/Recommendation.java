package in.amit.fitness.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;



@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="recommendation")
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false , foreignKey = @ForeignKey(name = "fk_recommendation_user"))
    @JsonIgnore
    private User user;
    @ManyToOne
    @JoinColumn(name = "activity_id" , nullable = false , foreignKey = @ForeignKey(name = "fk_recommendation_activity"))
    @JsonIgnore
    private Activity activity;
    private String type ;
    @Column(length = 2000) // we applied bcz sql have default length 255 to increase it
    private String recommendation;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private List<String> Suggestion ;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private List <String> Improvement ;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private  List<String>safety ;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}
