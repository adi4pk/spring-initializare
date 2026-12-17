package cafeneaspring;

import cafeneaspring.comenzi.service.ComandaServiceImpl;
import cafeneaspring.produse.service.ProdusServiceImpl;
import cafeneaspring.view.ViewCafenea;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@SpringBootApplication
@Component
public class CafeneaSpringApplication implements CommandLineRunner {
    private ViewCafenea view;
    private ApplicationContext context;

    public static void main(String[] args) {
        SpringApplication.run(CafeneaSpringApplication.class, args);
    }

    public CafeneaSpringApplication(ViewCafenea view,ApplicationContext context){
        this.view = view;
        this.context=context;
    }

//ApplicationContext mereu instantiat in SpringApplication constructor

    @Override
    public void run(String... args) throws Exception {

        System.err.println("[Servicii] " + String.join(", ",
                context.getBeanNamesForAnnotation(Service.class)));
        view.start();
//        System.out.println("==============");
//        System.out.println(context.getEnvironment().getProperty("spring.application.name"));
//        System.out.println(context.getId());
//        System.out.println(Arrays.toString(context.getBeanNamesForAnnotation(Repository.class)));
//        System.out.println(context.getBeanNamesForAnnotation(Service.class));       //[Ljava.lang.String;@65xxxx - adresa array-ului de Stringuri
//
//        String output = "[Servicii] ";
//
//        for (String bean : context.getBeanNamesForAnnotation(Service.class)){
//            output+= bean + " ";
//        }
//
//        System.out.println(output);
//
////        String[] beans = context.getBeanDefinitionNames();        //printeaza toate beanurile
////
//
//        String date = "[Date] ";
//        for (String bean: context.getBeanNamesForAnnotation(Repository.class)){
//            date+= bean + " ";
//        }
//
//        System.out.println(date);
//
//
//        System.out.println(context.getEnvironment().getProperty("spring.application.name"));
//
//        view.start();
    }
}
