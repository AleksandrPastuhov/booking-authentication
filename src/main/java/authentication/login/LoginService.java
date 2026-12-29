package authentication.login;

import authentication.domain.TokenPair;
import authentication.domain.User;
import authentication.security.UserDetailsService;
import authentication.utils.JwtTokenUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserDetailsService userDetailsService;
    private final JwtTokenUtils jwtTokenUtils;
    private final AuthenticationManager authenticationManager;

    public TokenPair login(String login, String password) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(login, password)
        );
        if(!(auth.getPrincipal() instanceof UserDetails userDetails)) {
            throw new IllegalStateException(
                    "Unexpected principal type: " + auth.getPrincipal().getClass()
            );
        }
        String accessToken = jwtTokenUtils.generateAccessToken(userDetails);
        String refreshToken = jwtTokenUtils.generateRefreshToken(userDetails);
        return new TokenPair(accessToken, refreshToken);
    }
}
