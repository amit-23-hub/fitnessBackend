package in.amit.fitness.controller;


import in.amit.fitness.Model.Recommendation;
import in.amit.fitness.services.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recommendation")
public class  RecommendationController {
    private RecommendationService recommendationService;

    @PostMapping("/")
    public ResponseEntity<Recommendation> generateRecommendation(@RequestBody requestRecommendation recommendation){

        return ResponseEntity.ok( recommendationService.g(recommendation) )
    }
}
