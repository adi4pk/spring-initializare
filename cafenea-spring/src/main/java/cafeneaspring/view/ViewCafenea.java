package cafeneaspring.view;

import cafeneaspring.app.CafeneaProperties;
import cafeneaspring.produse.model.Produs;
import cafeneaspring.produse.repository.ProdusRepository;
import cafeneaspring.produse.repository.ProdusRepositoryImpl;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ViewCafenea {

    private final ProdusRepository produsRepository;
    private final CafeneaProperties cafeneaProperties;
    private final Scanner scanner;
    private MeniuCafenea meniuCafenea;

    public ViewCafenea(ProdusRepositoryImpl produsRepository, CafeneaProperties cafeneaProperties, MeniuCafenea meniuCafenea, Scanner scanner){
        this.produsRepository = produsRepository;
        this.cafeneaProperties = cafeneaProperties;
        this.meniuCafenea = meniuCafenea;


        for (Produs produs : produsRepository.listProduse()){
            System.out.println(produs.toString());
        }
//        System.out.println(produsRepository.listProduse());
        this.scanner = scanner;
    }

    public void start(){
        System.out.println("Cafeneaua s-a deschis!");
        meniuCafenea.afiseazaOptiuni();

        boolean running = true;
        while(running){
            meniuCafenea.afiseazaOptiuni();
            running = Integer.parseInt(scanner.nextLine());
            }

        }

    }

}

