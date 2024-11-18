package security;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.stream.Collectors;

public class Filter1 extends AbstractAuthenticationProcessingFilter {

    public Filter1(AuthenticationManager authenticationManager, String url) {
        super(url);

        setAuthenticationManager(authenticationManager);
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request,
                                                HttpServletResponse response) throws IOException {

        String data = request.getReader().lines().collect(Collectors.joining("\n"));

        String[] pairs = data.split("&");
        String userName = pairs[0].split("=")[1];
        String pass = pairs[1].split("=")[1];

        if (!request.getMethod().equals("POST")) {
            throw new BadCredentialsException("");
        }

        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(userName, pass);

        return getAuthenticationManager().authenticate(token);
    }
}
