package service;

import java.sql.SQLException;

import corsiFormazioneDAO.AziendaFruitriceDAO;
import corsiFormazioneDAO.CorsoPersonalizzatoDAO;
import model.CorsoPersonalizzato;


public class CorsoPersonalizzatoService {

    private AziendaFruitriceDAO aziendaFruitriceDAO;
    private CorsoPersonalizzatoDAO corsoPersonalizzatoDAO;

    public CorsoPersonalizzatoService(AziendaFruitriceDAO aziendaFruitriceDAO, CorsoPersonalizzatoDAO corsoPersonalizzatoDAO) {
        this.aziendaFruitriceDAO = aziendaFruitriceDAO;
        this.corsoPersonalizzatoDAO = corsoPersonalizzatoDAO;
    }

    public void richiediCorsoPersonalizzato(CorsoPersonalizzato corso) throws IllegalArgumentException, SQLException {
        // Verifica se l'azienda fruitrice esiste
        if (!aziendaFruitriceDAO.esisteAzienda(corso.getPartitaIvaFruitrice())) {
            throw new IllegalArgumentException("L'azienda con partita IVA " + corso.getPartitaIvaFruitrice() + " non esiste.");
        }

        // Calcola la spesa totale dell'azienda
        double spesaTotale = corsoPersonalizzatoDAO.calcolaSpesaTotale(corso.getPartitaIvaFruitrice());

        // Verifica il limite di spesa (40.000 euro)
        if (spesaTotale + corso.getCosto() > 40000) {
            throw new IllegalArgumentException("L'azienda ha superato il limite di spesa di 40.000 euro.");
        }

        // Converti le date in java.sql.Date
        java.util.Date dataInizio = corso.getDataInizio(); 
        java.util.Date dataFine = corso.getDataFine(); 

        // Imposta le date nel corso
        corso.setDataInizio(dataInizio);
        corso.setDataFine(dataFine);

        // Aggiungi il corso personalizzato al database
        corsoPersonalizzatoDAO.create(corso);
        System.out.println("Corso personalizzato richiesto con successo.");
    }
}



