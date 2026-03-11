package ui;

import corsiFormazioneDAO.CorsoDAO;
import corsiFormazioneDAO.CorsoPersonalizzatoDAO;
import corsiFormazioneDAO.DocenteDAO;
import model.Corso;
import model.CorsoACatalogo;
import model.CorsoPersonalizzato;
import model.Docente;
import model.AziendaFruitrice;
import model.Classe;
import model.AziendaErogatrice;
import service.AziendaClasseService;
import service.AziendaErogatriceService;
import service.AziendaFruitriceService;
import service.ClasseService;
import service.CorsoACatalogoService;
import service.DocenteService;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

import corsiFormazioneDAO.AziendaErogatriceDAO;
import corsiFormazioneDAO.AziendaFruitriceDAO;
import corsiFormazioneDAO.ClasseDAO;
import corsiFormazioneDAO.CorsoACatalogoDAO;

public class Main {
    public static void main(String[] args) throws ParseException, SQLException {
        // Creazione oggetti per DAO
        CorsoDAO corsoDAO = new CorsoDAO();
        AziendaErogatriceDAO aziendaerogatriceDAO = new AziendaErogatriceDAO();
        AziendaFruitriceDAO aziendafruitriceDAO = new AziendaFruitriceDAO();

        DocenteDAO docenteDAO = new DocenteDAO();
        CorsoPersonalizzatoDAO corsoPersonalizzatoDAO = new CorsoPersonalizzatoDAO();
        ClasseDAO classeDAO = new ClasseDAO();
        CorsoACatalogoDAO corsoacatologoDAO = new CorsoACatalogoDAO();
        
        // Creazione oggetti per Service
        AziendaClasseService aziendaService = new AziendaClasseService();
        DocenteService docenteService = new DocenteService(docenteDAO);
        ClasseService classeService = new ClasseService();
        CorsoACatalogoService corsoacatalogoservice = new CorsoACatalogoService(corsoacatologoDAO);
        AziendaErogatriceService aziendaerogatriceservice = new AziendaErogatriceService(aziendaerogatriceDAO);
        AziendaFruitriceService aziendafruitriceservice = new AziendaFruitriceService();

        // 1. Registrazione di un corso a catalogo
        Corso nuovoCorso = new Corso(7, "Ia corso", 350, "software", "ibrida", "ia per tutti");
        corsoDAO.create(nuovoCorso);  

        CorsoACatalogo nuovoCorsoACatalogo = new CorsoACatalogo(7, "tecnologia", 1000, "ia e machine learning", "Ia per tutti");
        corsoacatologoDAO.create(nuovoCorsoACatalogo);  // Ora inserisci il CorsoACatalogo
        System.out.println("Corso registrato: " + nuovoCorso);

        // 2. Iscrizione di un'azienda ad una classe

        // Correggi la creazione delle date
        java.sql.Date dataInizioclasse = java.sql.Date.valueOf("2024-05-15");
        java.sql.Date dataFineclasse = java.sql.Date.valueOf("2024-06-15");
        java.sql.Date dataScadenza = java.sql.Date.valueOf("2024-07-15");
        
        

        AziendaFruitrice azienda = new AziendaFruitrice("11115114124", 5000, "missione", "tipo", "Azienda spa", "Milano");
        aziendafruitriceDAO.create(azienda);
        Classe nuovaClasse = new Classe(7, dataInizioclasse, dataFineclasse, dataScadenza, "11223344556");
        classeDAO.create(nuovaClasse);
        aziendaService.iscriviAziendaAClasse(azienda.getPartitaIva(), nuovaClasse.getIdCorso(), nuovaClasse.getDataInizio());
        System.out.println("Azienda iscritta alla classe: " + nuovaClasse);

        // 3. Richiesta di un corso personalizzato
        

        java.sql.Date dataInizio = java.sql.Date.valueOf("2024-08-01");
        java.sql.Date dataFine = java.sql.Date.valueOf("2024-09-01");

     

        
        CorsoPersonalizzato corsoPersonalizzato = new CorsoPersonalizzato(7, dataInizio, dataFine, 1200, "F", 12, "12345678901");
        corsoPersonalizzatoDAO.create(corsoPersonalizzato);
        System.out.println("Corso personalizzato richiesto: " + corsoPersonalizzato);

        // 4. Aggiunta di un nuovo docente/tutor ad una classe

        // Parsing delle date da stringhe
        java.sql.Date dataAssunzione = java.sql.Date.valueOf("2024-04-01");

        Docente docente = new Docente("CF12345678921", "vvvvv", "ssss", "aa", dataAssunzione);
        
        docenteDAO.create(docente);
        docenteService.verificaPossibilitaAssegnazione("CF12345678921", 7);
        
        System.out.println("Docente aggiunto alla classe: " + docente);

        // 5. Modifica del docente/tutor a cui è affidato un corso personalizzato
        Docente nuovodocente = new Docente("CF12345678421", "fffff", "bbbb", "aa", dataAssunzione);        
        docenteDAO.create(nuovodocente);
        docenteService.verificaPossibilitaAssegnazione("CF12345678421", 7);
        docenteService.modificaAssegnazioneDocenteACorso(7, "CF12345678921", "CF12345678421", dataInizio);
        System.out.println("Docente modificato per il corso personalizzato: " + nuovodocente);

        // 6. Stampa di tutti i corsi a catalogo messi a disposizione da un’azienda erogatrice
        // Ottieni la lista dei corsi a catalogo
        List<CorsoACatalogo> corsi = corsoacatalogoservice.getCorsiPerAziendaErogatrice("11223344556");

        // Stampa i corsi ottenuti
        if (corsi.isEmpty()) {
            System.out.println("Nessun corso a catalogo trovato per l'azienda con partita IVA: " + "11223344556");
        } else {
            System.out.println("Corsi a catalogo per l'azienda con partita IVA: " + "11223344556");
            for (CorsoACatalogo corso : corsi) {
                System.out.println(corso); 
            }
        }

        // 7. Stampa di tutte le aziende erogatrici non impegnate in corsi personalizzati
        aziendaerogatriceservice.stampaAziendeNonImpegnate();

        // 8. Verifica della possibilità di assegnare un tutor/docente ad un corso
        String puòAssegnareDocente = docenteService.verificaPossibilitaAssegnazione("CF12345678421", 7);
        System.out.println("Posso assegnare il docente? " + puòAssegnareDocente);

        // 9. Verifica l’eventuale presenza di tutor attualmente non coinvolti in corsi
        // Ottieni la lista dei docenti 
        List<String> docenti = docenteService.verificaTutorNonCoinvolti();

        // Stampa i docenti ottenuti
        if (docenti.isEmpty()) {
            System.out.println("Nessun docente trovato");
        } else {
            System.out.println("Docenti:");
            for (String nomedocente : docenti) {
                System.out.println(nomedocente); 
            }
        }

        // 10. Per ciascun corso a catalogo, stampare il numero totale di discenti
        corsoacatalogoservice.stampaNumeroDiscentiPerCorsoCatalogo();
        
        // 11. Stampa i dati del docente/tutor maggiormente impiegato in corsi
        Docente docentemax = docenteService.getDocentePiuImpegnato();
        System.out.println("Docente più impegnato: " + docentemax);
        
        // 12. Stampa di tutti i corsi a catalogo per i quali non si è mai formata più di una classe
        // Ottieni la lista dei corsi 
        List<CorsoACatalogo> corsimax = corsoacatalogoservice.getCorsiConMaxUnaClasse();

        // Stampa il corso ottenuto
        if (corsimax.isEmpty()) {
            System.out.println("Nessun corso trovato");
        } else {
            System.out.println("corso:");
            for (CorsoACatalogo nomecorso : corsimax) {
                System.out.println(nomecorso); 
            }
        }
        
        // 13. Stampa dei dati delle aziende erogatrici, compreso il ricavo totale che hanno ottenuto
        // Ottieni la lista delle aziende 
        List<AziendaErogatrice> aziende = aziendaerogatriceservice.getRicaviTotali();
        
        // Stampa le aziende
        if (aziende.isEmpty()) {
            System.out.println("Nessuna azienda trovata");
        } else {
            System.out.println("Aziende:");
            for (AziendaErogatrice aziendaeroga : aziende) {
                System.out.println(aziendaeroga); 
            }
        }

        // 14. Stampa di ogni classe, compreso il ricavo ottenuto mediante la definizione della stessa
        classeService.stampaRicaviPerClasse();

        // 15. Stampa una classifica delle aziende fruitrici sulla base del numero di servizi che ha richiesto
        // Ottieni la lista delle aziende 
        List<Map<String, Object>> aziendefruitri = aziendafruitriceservice.getClassificaAziende();
        
        // Stampa le aziende ottenute
        if (aziendefruitri.isEmpty()) {
            System.out.println("Nessuna azienda trovata");
        } else {
            System.out.println("Aziende:");
            for (Map<String, Object> aziendafruitri : aziendefruitri) {
                System.out.println(aziendafruitri); 
            }
        }   
    }
}
