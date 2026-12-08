package cafeneaspring.produse.service;

import cafeneaspring.produse.model.Produs;

import java.util.List;
import java.util.Optional;

public interface ProdusService {

    List<Produs> listProduse();

    Optional<Produs> findById(int id);
}
