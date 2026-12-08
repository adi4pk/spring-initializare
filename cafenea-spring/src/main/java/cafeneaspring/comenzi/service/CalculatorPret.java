package cafeneaspring.comenzi.service;

import cafeneaspring.comenzi.model.Comanda;
import cafeneaspring.produse.model.Produs;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CalculatorPret {

    private final double tva;

    public CalculatorPret(@Value("${cafenea.tva}") double tva) {
        this.tva = tva;
    }

    public double subtotal(Comanda comanda) {
        return comanda.getProduse().stream().mapToDouble(Produs::getPret).sum();
    }

    public double tva(Comanda comanda) {
        return subtotal(comanda) * tva;
    }

    public double total(Comanda comanda) {
        return subtotal(comanda) + tva(comanda);
    }
}
