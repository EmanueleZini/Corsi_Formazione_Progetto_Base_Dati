package service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import corsiFormazioneDAO.ClasseDAO;

public class ClasseService {
	
	private ClasseDAO classeDAO;

    // Costruttore
    public ClasseService() {
        this.classeDAO = new ClasseDAO();
    }

    // Metodo per stampare i ricavi per classe (solo corsi a catalogo)
    public void stampaRicaviPerClasse() {
        try {
            List<Map<String, Object>> ricavi = classeDAO.getRicavoPerClasse();
            for (Map<String, Object> ricavo : ricavi) {
                System.out.println("Corso: " + ricavo.get("TitoloCorso") + ", Inizio: " + ricavo.get("DataInizio") + 
                                   ", Fine: " + ricavo.get("DataFine") + ", Azienda: " + ricavo.get("NomeAzienda") + 
                                   ", Ricavo Totale: " + ricavo.get("RicavoTotale"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}
