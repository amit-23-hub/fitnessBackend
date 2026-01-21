package in.amit.fitness.controller;

import in.amit.fitness.Model.User;
import in.amit.fitness.dto.RegisterRequest;
import in.amit.fitness.dto.RegisterResponse;
import in.amit.fitness.services.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService ;

    @PostMapping("/register")              // ResponseEntity status code bhejta hai
    public ResponseEntity< RegisterResponse> register(@RequestBody RegisterRequest registerRequest){
        return ResponseEntity.ok( userService.register(registerRequest)) ;
    }
}
