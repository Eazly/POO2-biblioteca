package it.unibas.progettorest.service;

import it.unibas.progettorest.modello.Libro;
import it.unibas.progettorest.modello.Prestito;
import it.unibas.progettorest.modello.Utente;
import it.unibas.progettorest.modello.dto.CredenzialiDTO;
import it.unibas.progettorest.modello.dto.PrestitoInDTO;
import it.unibas.progettorest.modello.dto.PrestitoOutDTO;
import it.unibas.progettorest.persistenza.DAOFactory;
import it.unibas.progettorest.util.JWTUtil;
import it.unibas.progettorest.util.Mapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityNotFoundException;
import jakarta.ws.rs.NotFoundException;
import java.util.List;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ApplicationScoped
public class ServiceUtente {
    
    public String login(CredenzialiDTO credenzialiDTO){
        Optional<Utente> optUtente = DAOFactory.getInstance().getDaoUtente().findByEmail(credenzialiDTO.getEmail());
        if(optUtente.isEmpty()){
            throw new SecurityException("Credenziali non corrette");
        }
        if(optUtente.get().getPassword().equals(credenzialiDTO.getPassword())){
            return JWTUtil.generaToken(credenzialiDTO.getEmail());
        }
        return null;
    }
    
    
    public List<PrestitoOutDTO> getPrestitiUtente(String emailUtente){
        Utente utente = DAOFactory.getInstance().getDaoUtente().findByEmail(emailUtente).get();
        if(utente == null){
            throw new IllegalArgumentException("Utente non esistente");
        }
        List<Prestito> prestiti = utente.getListaPrestiti();
        return Mapper.map(prestiti, PrestitoOutDTO.class);
    }
    
    
    // CREAZIONE DI UN NUOVO PRESTITO DATA EMAIL UTENTE E PRESTITOINDTO, DI RITORNO PRESTITO ID
    public Long creaPrestito(String emailUtente, PrestitoInDTO dto){
        if(dto.getDataFine().isBefore(dto.getDataInizio())){
            throw new IllegalArgumentException("Data inserita non valida");
        }
        Utente utente = DAOFactory.getInstance().getDaoUtente().findByEmail(emailUtente).get();
        if(utente == null){
            throw new IllegalArgumentException("Utente non esistente");
        }
        Prestito prestito = new Prestito(dto.getDataInizio(), dto.getDataFine(), utente);
        for (Long idLibro : dto.getIdLibri()){
            Libro libro = DAOFactory.getInstance().getDaoLibro().findById(idLibro);
            if(libro == null){
                throw new EntityNotFoundException("Libro non esistente");
            }
            prestito.getLibri().add(libro);
        }
        utente.getListaPrestiti().add(prestito);
        DAOFactory.getInstance().getDaoPrestito().makePersistent(prestito);
        DAOFactory.getInstance().getDaoUtente().makePersistent(utente);
        return prestito.getId();
    }
}
