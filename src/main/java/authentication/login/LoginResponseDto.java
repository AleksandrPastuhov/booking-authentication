package authentication.login;

public record LoginResponseDto(
        String accessToken,
        String refreshToken
) {}
