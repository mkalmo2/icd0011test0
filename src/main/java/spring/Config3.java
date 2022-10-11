package spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

@Configuration
@Profile("p2")
@PropertySource("classpath:/application2.properties")
public class Config3 {

    @Bean("userName")
    public String userName(Environment env) {
        return env.getProperty("adminUserName");
    }

}