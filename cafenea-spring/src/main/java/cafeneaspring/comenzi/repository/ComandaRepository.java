package cafeneaspring.comenzi.repository;



import cafeneaspring.comenzi.model.Comanda;

import java.util.List;

public interface ComandaRepository {

    void addComanda(Comanda comanda);

    List<Comanda> listComenzi();

    int nextId();
}
