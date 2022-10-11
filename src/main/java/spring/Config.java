package spring;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

@PropertySource("classpath:/application.properties")
@ComponentScan(basePackages = {"spring"})
public class Config {

    @Bean
    public UserService getTemplate(UserDao dao, @Qualifier("userName") String userName) {
        return UserServiceBuilder.build(dao, userName);
    }

    @Bean
    public UserDao createUserDao() {
        return new UserDao();
    }

}