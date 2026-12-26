package authentication.registration;

import authentication.domain.RoleRepository;
import authentication.domain.User;
import authentication.domain.UserRepository;
import authentication.domain.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final Logger log = LoggerFactory.getLogger(RegistrationService.class);
    private final PasswordEncoder passwordEncoder;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Transactional
    public User createUser(User createUser) {
        if(userRepository.existsByLogin(createUser.getLogin())) {
            throw new UserAlreadyExistsException(createUser.getLogin());
        }
        createUser.setRoles(List.of(roleRepository.findByName("ROLE_USER").orElseThrow(
                () -> new IllegalStateException("Role ROLE_USER not found in database"))
        ));

        createUser.setPassword(bCryptPasswordEncoder.encode(createUser.getPassword()));
        userRepository.save(createUser);
        log.info("Create user:{}", createUser.getUsername());

        return createUser;
    }
}
