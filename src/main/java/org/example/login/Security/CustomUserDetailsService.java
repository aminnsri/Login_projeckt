package org.example.login.Security;
import lombok.AllArgsConstructor;
import org.example.login.model.Administrator;
import org.example.login.model.Librarian;
import org.example.login.model.Regular_user;
import org.example.login.model.User;
import org.example.login.repository.LoginRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;
@AllArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final LoginRepository userRepository;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByname(username)
                .orElseThrow(
                        () -> new UsernameNotFoundException(
                                "User not found"
                        )
                );

        String role;

        if (user instanceof Administrator) {

            role = "ROLE_ADMIN";

        } else if (user instanceof Librarian) {

            role = "ROLE_LIBRARIAN";

        } else if (user instanceof Regular_user) {

            role = "ROLE_USER";

        } else {

            throw new UsernameNotFoundException(
                    "Unknown user type"
            );
        }

        return new org.springframework.security.core.userdetails.User(
                user.getName(),
                user.getPassword(),
                Collections.singletonList(
                        new SimpleGrantedAuthority(role)
                )
        );
    }
}


//ساختار Spring Security اجازه می‌دهد هر کاربر چند مجوز داشته باشد؛ مثلاً ممکن است کاربری هم‌زمان دو مجوز داشته باشد