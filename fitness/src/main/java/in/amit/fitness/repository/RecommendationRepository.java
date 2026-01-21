package in.amit.fitness.repository;

import in.amit.fitness.Model.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecommendationRepository extends JpaRepository<Recommendation, Integer> {

}
