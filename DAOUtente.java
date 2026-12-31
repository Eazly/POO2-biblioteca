package it.unibas.progettorest.persistenza.mock;

import it.unibas.progettorest.modello.Utente;
import it.unibas.progettorest.persistenza.DAOException;
import it.unibas.progettorest.persistenza.IDAOUtente;
import java.util.Optional;

public class DAOUtente extends DAOGenericoMock<Utente> implements IDAOUtente{

    @Override
    public Optional<Utente> findByEmail(String email) throws DAOException{
        for(Utente utente : findAll()){
            if(utente.getEmail().equalsIgnoreCase(email)){
                return utente;
            }
        }
        return null;
    }
    
}
