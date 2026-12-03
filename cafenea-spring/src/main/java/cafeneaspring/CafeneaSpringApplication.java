package cafeneaspring;

import cafeneaspring.view.ViewCafenea;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
@Component
public class CafeneaSpringApplication implements CommandLineRunner {
    private ViewCafenea view;

    public static void main(String[] args) {
        SpringApplication.run(CafeneaSpringApplication.class, args);
    }

    public CafeneaSpringApplication(ViewCafenea view){
        this.view = view;
    }



    @Override
    public void run(String... args) throws Exception {
        view.start();
    }
}
