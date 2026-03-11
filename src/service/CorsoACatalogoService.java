package service;
import java.util.List;
import java.util.Map;

import corsiFormazioneDAO.CorsoACatalogoDAO;
import model.CorsoACatalogo;

public class CorsoACatalogoService {
    private CorsoACatalogoDAO corsoDAO;

    public CorsoACatalogoService(CorsoACatalogoDAO corsoDAO) {
        this.corsoDAO = corsoDAO;
    }

    // Metodo per ottenere i corsi a catalogo offerti da una determinata azienda
    public List<CorsoACatalogo> getCorsiPerAziendaErogatrice(String partitaIVA) {
        if (partitaIVA == null || partitaIVA.isEmpty()) {
            throw new IllegalArgumentException("La partita IVA non può essere nulla o vuota.");
        }
        try {
            return corsoDAO.getCorsiACatalogoPerAzienda(partitaIVA);
        } catch (Exception e) {
            // Log dell'errore (usa un framework di logging se disponibile)
            System.err.println("Errore durante il recupero dei corsi per l'azienda con partita IVA: " + partitaIVA);
            e.printStackTrace();
            // Rilancia un'eccezione applicativa personalizzata (opzionale)
            throw new RuntimeException("Impossibile recuperare i corsi per l'azienda specificata.", e);
        }
    }
    
 // Metodo per stampare il numero totale di discenti per ciascun corso a catalogo
    public void stampaNumeroDiscentiPerCorsoCatalogo() {
        Map<String, Integer> discentiPerCorso = corsoDAO.getNumeroDiscentiPerCorsoCatalogo();
        
        if (discentiPerCorso.isEmpty()) {
            System.out.println("Nessun dato disponibile.");
        } else {
            System.out.println("Numero di discenti per corso a catalogo:");
            for (Map.Entry<String, Integer> entry : discentiPerCorso.entrySet()) {
                System.out.println("Corso: " + entry.getKey() + " - Discenti: " + entry.getValue());
            }
        }
    }
    
    public List<CorsoACatalogo> getCorsiConMaxUnaClasse() {
        return corsoDAO.trovaCorsiConMaxUnaClasse();
    }
}

