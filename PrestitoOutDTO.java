package it.unibas.progettorest.modello.dto;

import it.unibas.progettorest.modello.Libro;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrestitoOutDTO {
    
    private Long id;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private int durataGiorni;
    private List<Libro> libri = new ArrayList<>();
    
}
