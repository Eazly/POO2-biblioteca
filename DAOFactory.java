package it.unibas.progettorest.persistenza;

import it.unibas.progettorest.modello.Configurazione;

import static it.unibas.progettorest.enums.EStrategiaPersistenza.DB_HIBERNATE;
import it.unibas.progettorest.persistenza.mock.DAOLibro;
import it.unibas.progettorest.persistenza.mock.DAOPrestito;
import it.unibas.progettorest.persistenza.mock.DAOUtente;

public class DAOFactory {

    private static final DAOFactory singleton = new DAOFactory();
    
    private IDAOUtente daoUtente;
    private IDAOLibro daoLibro;
    private IDAOPrestito daoPrestito;

    public static DAOFactory getInstance() {
        return singleton;
    }

    private DAOFactory() {
        if (Configurazione.getInstance().getStrategiaDb().equals(DB_HIBERNATE)) {

        } else {
            this.daoUtente = new DAOUtente();
            this.daoLibro = new DAOLibro();
            this.daoPrestito = new DAOPrestito();
        }
    }

}
