package it.unibas.progettorest.persistenza.mock;

import it.unibas.progettorest.modello.Libro;
import it.unibas.progettorest.persistenza.DAOException;
import it.unibas.progettorest.persistenza.IDAOLibro;
import java.util.ArrayList;
import java.util.List;

public class DAOLibro extends DAOGenericoMock<Libro> implements IDAOLibro {

    @Override
    public List<Libro> findByAutoreEGenere(String autore, String genere) throws DAOException{
        List<Libro> libriFiltrati = new ArrayList<>();
        for(Libro libro : findAll()){
            if( (libro.getAutore().equalsIgnoreCase(autore) || autore == null ) && (libro.getGenere().equalsIgnoreCase(autore) || genere == null) ) {
                libriFiltrati.add(libro);
            }
        }
        return libriFiltrati;
    }
    
}
