package it.unibas.progettorest.persistenza;

import it.unibas.progettorest.modello.Libro;
import java.util.List;

public interface IDAOLibro extends IDAOGenerico<Libro>{
    
    List<Libro> findByAutoreEGenere(String autore, String genere) throws DAOException;
    
}
