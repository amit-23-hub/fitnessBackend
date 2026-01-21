package in.amit.fitness.repository;

import in.amit.fitness.Model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

                                                      //< modelname , primary key type>
public interface ActivityRepository extends JpaRepository<Activity,String> {
    List<Activity> FindByUserId(String userId);
}
