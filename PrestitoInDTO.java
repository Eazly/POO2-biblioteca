package it.unibas.progettorest.modello.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrestitoInDTO {
    
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private List<Long> idLibri = new ArrayList<>();
    
}
