package cafeneaspring.comenzi.service;

import cafeneaspring.comenzi.model.Comanda;
import cafeneaspring.comenzi.repository.ComandaRepository;
import cafeneaspring.comenzi.repository.ComandaRepositorySingleton;
import cafeneaspring.produse.model.Produs;
import cafeneaspring.produse.service.ProdusService;
import org.springframework.stereotype.Component;


import java.util.List;
import java.util.Optional;

@Component
public class ComandaServiceImpl implements ComandaService {

    private final ComandaRepository comandaRepository;
    private final ProdusService produsService;
    private final CalculatorPret calculatorPret;

    public ComandaServiceImpl(ProdusService produsService) {
        comandaRepository = ComandaRepositorySingleton.getINSTANCE();
        calculatorPret = new CalculatorPret(0.21);
        this.produsService=produsService;
    }

    @Override
    public Comanda comandaNoua() {
        return new Comanda(comandaRepository.nextId());
    }

    @Override
    public boolean adaugaProdus(Comanda comanda, int produsId) {
        Optional<Produs> produs = produsService.findById(produsId);
        produs.ifPresent(comanda::adaugaProdus);
        return produs.isPresent();
    }

    @Override
    public void finalizeaza(Comanda comanda) {
        comandaRepository.addComanda(comanda);
    }

    @Override
    public List<Comanda> listComenzi() {
        return comandaRepository.listComenzi();
    }

    @Override
    public double subtotal(Comanda comanda) {
        return calculatorPret.subtotal(comanda);
    }

    @Override
    public double tva(Comanda comanda) {
        return calculatorPret.tva(comanda);
    }

    @Override
    public double total(Comanda comanda) {
        return calculatorPret.total(comanda);
    }
}
