package cafeneaspring.view;

import cafeneaspring.app.CafeneaProperties;
import cafeneaspring.produse.model.Produs;
import cafeneaspring.produse.repository.ProdusRepository;
import cafeneaspring.produse.repository.ProdusRepositoryImpl;
import org.springframework.stereotype.Component;

@Component
public class ViewCafenea {

    private final ProdusRepository produsRepository;
    private final CafeneaProperties cafeneaProperties;

    public ViewCafenea(ProdusRepositoryImpl produsRepository, CafeneaProperties cafeneaProperties){
        this.produsRepository = produsRepository;
        this.cafeneaProperties = cafeneaProperties;


        for (Produs produs : produsRepository.listProduse()){
            System.out.println(produs.toString());
        }
//        System.out.println(produsRepository.listProduse());
    }

    public void start(){
        System.out.println("Cafeneaua s-a deschis!");
    }

}
