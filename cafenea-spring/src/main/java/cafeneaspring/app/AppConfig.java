package cafeneaspring.app;

import cafeneaspring.comenzi.service.CalculatorPret;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.Scanner;

@Configuration      //vs Component?
@EnableConfigurationProperties(CafeneaProperties.class)
@PropertySource("classpath:program.properties")
public class AppConfig {


    @Value("${cafenea.tva}")
    private double tva;

//    @Bean
//    public CalculatorPret calculatorPret(@Value("${cafenea.tva}")double tva){
//        return new CalculatorPret(tva);
//    }
}
