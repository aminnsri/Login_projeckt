package org.example.login.service;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.example.login.dto.RegisterRequest;
import org.example.login.model.Regular_user;
import org.example.login.model.User;
import org.example.login.repository.LoginRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Getter
@Setter
public class LoginService implements LoginServiceInterface {
    private final LoginRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User RegisterUser(RegisterRequest request) {


       if(userRepository.existsByName(request.getName())) {
           throw new IllegalArgumentException("Username is already in use");
       }


        if (!request.getPassword()
                .equals(request.getConfirmPassword())) {

            throw new IllegalArgumentException(
                    "Passwords do not match"
            );
        }

        Regular_user user = new Regular_user();

        user.setName(request.getName());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        return userRepository.save(user);
    }




}
