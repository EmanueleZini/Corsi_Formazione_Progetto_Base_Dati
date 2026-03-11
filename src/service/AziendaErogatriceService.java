package service;

import java.sql.SQLException;
import java.util.List;

import corsiFormazioneDAO.AziendaErogatriceDAO;
import model.AziendaErogatrice;

public class AziendaErogatriceService {
	
	
    private AziendaErogatriceDAO aziendaDAO;

    public AziendaErogatriceService(AziendaErogatriceDAO aziendaDAO) {
        this.aziendaDAO = aziendaDAO; 
   }
    
	public void stampaAziendeNonImpegnate() {
	    List<AziendaErogatrice> aziende = aziendaDAO.getAziendeNonImpegnateInCorsiPersonalizzati();
	    
	    if (aziende.isEmpty()) {
	        System.out.println("Non ci sono aziende non impegnate in corsi personalizzati.");
	    } else {
	        aziende.forEach(azienda -> System.out.println(azienda));
	    }
	}
	
	public List<AziendaErogatrice> getRicaviTotali() {
        try {
            return aziendaDAO.calcolaRicaviTotali();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Errore durante il calcolo dei ricavi totali", e);
        }
    }
}

