package cafeneaspring.app;

import cafeneaspring.comenzi.service.CalculatorPret;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.Scanner;

@Configuration      //vs Component?
@EnableConfigurationProperties(CafeneaProperties.class)
@PropertySource("classpath:program.properties")
public class AppConfig {


@Bean
public Scanner scanner(){
    return new Scanner(System.in);
}
}

