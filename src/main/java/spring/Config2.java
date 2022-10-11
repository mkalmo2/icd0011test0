package spring;

import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;

@Configuration
@Profile("default | p1")
@PropertySource("classpath:/application.properties")
public class Config2 {

    @Bean("userName")
    public String userName(Environment env) {
        return env.getProperty("adminUserName");
    }

}