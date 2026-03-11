package service;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import corsiFormazioneDAO.CorsoDAO;
import corsiFormazioneDAO.DocenteDAO;
import db.DBConnection;
import model.Docente;

public class DocenteService {

    private DocenteDAO docenteDAO;

    public DocenteService(DocenteDAO docenteDAO) {
        this.docenteDAO = docenteDAO;
    }

    // Metodo per aggiungere un nuovo docente
    public void aggiungiDocente(Docente docente) throws SQLException {
        if (docenteDAO.read(docente.getCodiceFiscale()) != null) {
            throw new IllegalArgumentException("Il docente con codice fiscale " + docente.getCodiceFiscale() + " è già presente.");
        }
        docenteDAO.create(docente);
    }

    // Metodo per ottenere un docente per codice fiscale
    public Docente ottieniDocente(String codiceFiscale) throws SQLException {
        Docente docente = docenteDAO.read(codiceFiscale);
        if (docente == null) {
            throw new IllegalArgumentException("Docente non trovato.");
        }
        return docente;
    }

    // Metodo per aggiornare i dati di un docente
    public void aggiornaDocente(Docente docente) throws SQLException {
        if (docenteDAO.read(docente.getCodiceFiscale()) == null) {
            throw new IllegalArgumentException("Il docente con codice fiscale " + docente.getCodiceFiscale() + " non esiste.");
        }
        docenteDAO.update(docente);
    }

    // Metodo per eliminare un docente
    public void eliminaDocente(String codiceFiscale) throws SQLException {
        if (docenteDAO.read(codiceFiscale) == null) {
            throw new IllegalArgumentException("Il docente con codice fiscale " + codiceFiscale + " non esiste.");
        }
        docenteDAO.delete(codiceFiscale);
    }

    // Metodo per modificare l'assegnazione di un docente a un corso personalizzato
    public void modificaAssegnazioneDocenteACorso(int idCorso, String codiceFiscaleDocenteVecchio, 
    		String codiceFiscaleDocenteNuovo, Date nuovaDataInizio) throws SQLException {
        CorsoDAO corsoDAO = new CorsoDAO();
        if (corsoDAO.read(idCorso) == null) {
            throw new IllegalArgumentException("Il corso con ID " + idCorso + " non esiste.");
        }

        Docente docenteVecchio = docenteDAO.read(codiceFiscaleDocenteVecchio);
        Docente docenteNuovo = docenteDAO.read(codiceFiscaleDocenteNuovo);
        if (docenteVecchio == null) {
            throw new IllegalArgumentException("Il docente con codice fiscale " + codiceFiscaleDocenteVecchio + " non esiste.");
        }
        if (docenteNuovo == null) {
            throw new IllegalArgumentException("Il docente con codice fiscale " + codiceFiscaleDocenteNuovo + " non esiste.");
        }

        if (!docenteDAO.verificaLimiteCorsiPersonalizzati(codiceFiscaleDocenteNuovo)) {
            throw new IllegalArgumentException("Il docente con codice fiscale " + codiceFiscaleDocenteNuovo + " ha già raggiunto il limite di corsi.");
        }

        // Modifica l'assegnazione del docente
        String sqlDelete = "DELETE FROM assegnazione WHERE CF_DOCENTE = ? AND ID_CORSO = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmtDelete = conn.prepareStatement(sqlDelete)) {

            stmtDelete.setString(1, codiceFiscaleDocenteVecchio);
            stmtDelete.setInt(2, idCorso);
            stmtDelete.executeUpdate();
        }

        // Aggiungi la nuova assegnazione
        String sqlInsert = "INSERT INTO assegnazione (CF_DOCENTE, ID_CORSO, DATA_INIZIO) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmtInsert = conn.prepareStatement(sqlInsert)) {

            stmtInsert.setString(1, codiceFiscaleDocenteNuovo);
            stmtInsert.setInt(2, idCorso);
            stmtInsert.setDate(3, nuovaDataInizio);
            int rowsAffected = stmtInsert.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Assegnazione docente aggiornata con successo!");
            } else {
                System.out.println("Errore nell'aggiornare l'assegnazione del docente.");
            }
        }
    }

 // Metodo per verificare la possibilità di assegnare un docente ad un corso
    public String verificaPossibilitaAssegnazione(String cfDocente, int idCorso) {
        // Verifica se il docente è già assegnato a più di 3 corsi personalizzati
        int corsiPersonalizzatiAssegnati = docenteDAO.contaCorsiDocente(cfDocente);
        
        // Se il docente è già assegnato a 3 corsi personalizzati, non può essere assegnato ad un altro
        if (corsiPersonalizzatiAssegnati >= 3) {
            return "Impossibile assegnare il docente a un altro corso personalizzato. Superato il limite di 3 corsi.";
        }

        // Verifica se il docente è già assegnato a questo corso (è possibile se non lo è già)
        String assegnatoAlCorso = docenteDAO.verificaPossibilitaAssegnazione(cfDocente, idCorso);

        if (assegnatoAlCorso == "Non disponibile") {
            return "Il docente è già assegnato a questo corso.";
        }

        // Se il docente può essere assegnato, ritorniamo un messaggio di successo
        return "Il docente può essere assegnato al corso.";
    }
    
    // Metodo per verificare la presenza di tutor non coinvolti in corsi
    public List<String> verificaTutorNonCoinvolti() {
        // Chiamata al DAO per ottenere i tutor non coinvolti
        return docenteDAO.getTutorNonCoinvolti();
    }
    
    public Docente getDocentePiuImpegnato() {
        return docenteDAO.trovaDocentePiuImpegnato();
    }
}
