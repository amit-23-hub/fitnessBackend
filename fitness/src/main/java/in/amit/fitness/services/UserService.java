package in.amit.fitness.services;

import in.amit.fitness.Model.User;
import in.amit.fitness.dto.RegisterRequest;
import in.amit.fitness.dto.RegisterResponse;
import in.amit.fitness.repository.UserRepository;
import lombok.Builder;
import org.springframework.stereotype.Service;

@Service
@Builder
public class UserService {
    private UserRepository userRepository;


    public RegisterResponse register(RegisterRequest registerRequest) {
//        User user = new User( "000x" ,registerRequest.getFirstName() ,registerRequest.getLastName(), registerRequest.getEmail() , registerRequest.getPassword() , " " , " " ) ;

// easier to make reponse and which argumnet is not passed it set null
        User user= User.builder()
                .firstname(registerRequest.getFirstName())
                .lastname(registerRequest.getLastName())
                .email(registerRequest.getEmail())
                .password(registerRequest.getPassword())
                .build();

        User savedUser =   userRepository.save(user);
        return mapToResponse(savedUser);
    }

    private RegisterResponse mapToResponse(User savedUser) {

        RegisterResponse registerResponse = new RegisterResponse();
        registerResponse.setEmail(savedUser.getEmail());
        registerResponse.setPassword(savedUser.getPassword());
        registerResponse.setFirstName(savedUser.getFirstname());
        registerResponse.setLastName(savedUser.getLastname());

        return registerResponse;
    }
}
