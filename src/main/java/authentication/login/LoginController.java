package authentication.login;

import authentication.security.UserDetailsService;
import authentication.utils.JwtAccessTokenUtils;
import io.jsonwebtoken.JwtException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/login")
public class LoginController {

    private final UserDetailsService userDetailsService;
    private final JwtAccessTokenUtils jwtAccessTokenUtils;
    private final AuthenticationManager authenticationManager;

    @PostMapping
    public ResponseEntity<LoginResponseDto> login(
            @RequestBody @Valid LoginRequestDto loginRequestDto
    ) throws BadCredentialsException {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.login(), loginRequestDto.password()));
        UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequestDto.login());
        String token = jwtAccessTokenUtils.generateToken(userDetails);
        return ResponseEntity.ok(new LoginResponseDto(token));
    }
}
