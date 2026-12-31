package it.unibas.progettorest.persistenza.mock;

import it.unibas.progettorest.modello.Libro;
import it.unibas.progettorest.modello.Prestito;
import it.unibas.progettorest.modello.Utente;
import java.time.LocalDate;
import java.time.Month;

public class RepositoryMock extends RepositoryGenericoMock {

    private static final RepositoryMock singleton = new RepositoryMock();

    private RepositoryMock() {
        Utente u1 = new Utente("giannisalvatore@gmail.com", "gianni123");
        Utente u2 = new Utente("mariorossi@gmail.com", "rosso32");
        
        Libro l1 = new Libro("Il Viaggio", "RoccoRide", "Fantascienza", 2022);
        Libro l2 = new Libro("Mandragora", "Simpson", "Fantascienza", 2023);
        Libro l3 = new Libro("Assassin", "Rosvelt", "Giallo", 2026);
        
        Prestito p1 = new Prestito(LocalDate.of(2026, Month.MARCH, 12), LocalDate.of(2026, Month.MARCH, 29), u1);
        p1.getLibri().add(l1);
    }
    
    public static RepositoryMock getInstance() {
        return singleton;
    }

}
