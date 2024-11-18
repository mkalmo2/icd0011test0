package security;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.ExceptionHandlingConfigurer;

public class ConfigHelper {

    public static void EntryPointCustomizer(ExceptionHandlingConfigurer<HttpSecurity> conf) {
        conf.authenticationEntryPoint(new Filter3());
    }
}
