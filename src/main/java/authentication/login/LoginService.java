//package authentication.login;
//
//import authentication.domain.User;
//import authentication.domain.UserRepository;
//import authentication.registration.RegistrationService;
//import lombok.RequiredArgsConstructor;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//
//@Service
//@RequiredArgsConstructor
//public class LoginService {
//
//    private final UserRepository userRepository;
//    private final Logger log = LoggerFactory.getLogger(RegistrationService.class);
//    private final BCryptPasswordEncoder bCryptPasswordEncoder;
//
//    public User login(String login, String password) {
//        User user = userRepository.findByLogin(login)
//                .filter(u -> bCryptPasswordEncoder.matches(password, u.getPassword()))
//                .orElseThrow(InvalidCredentialsException::new);
//        return new User(login, password);
//    }
//}
