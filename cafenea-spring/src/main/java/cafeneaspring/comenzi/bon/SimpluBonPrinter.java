package cafeneaspring.comenzi.bon;

import cafeneaspring.comenzi.model.Comanda;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("simplu")
@Primary
public class SimpluBonPrinter implements BonPrinter{

    public void printeaza(Comanda comanda){

    }
}
