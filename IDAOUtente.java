package it.unibas.progettorest.persistenza;

import it.unibas.progettorest.modello.Utente;
import java.util.Optional;

public interface IDAOUtente extends IDAOGenerico<Utente>{
    
    Optional<Utente> findByEmail(String email) throws DAOException;
    
}
