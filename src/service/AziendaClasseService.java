package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import db.DBConnection;

public class AziendaClasseService {
	
	public void iscriviAziendaAClasse(String partitaIva, int classeId, Date date) {
	    // 0. Validazione della partita IVA
	    if (partitaIva == null || partitaIva.length() != 11 || !partitaIva.matches("[0-9]+")) {
	        System.out.println("Partita IVA non valida. Deve essere un numero di 11 caratteri.");
	        return;
	    }

	    // 1. Verifica se l'azienda e la classe esistono nel database
	    String checkAziendaQuery = "SELECT COUNT(*) FROM azienda_fruitrice WHERE PARTITA_IVA = ?";
	    String checkClasseQuery = "SELECT COUNT(*) FROM classe WHERE ID_CORSO = ? AND DATA_INIZIO = ?";

	    try (Connection con = DBConnection.create();
	         PreparedStatement checkAziendaStmt = con.prepareStatement(checkAziendaQuery);
	         PreparedStatement checkClasseStmt = con.prepareStatement(checkClasseQuery)) {

	        // Verifica se l'azienda esiste
	        checkAziendaStmt.setString(1, partitaIva);
	        ResultSet rsAzienda = checkAziendaStmt.executeQuery();
	        if (rsAzienda.next() && rsAzienda.getInt(1) == 0) {
	            System.out.println("L'azienda con la partita IVA: " + partitaIva + " non esiste.");
	            return;
	        }

	        // Verifica se la classe esiste
	        checkClasseStmt.setInt(1, classeId);
	        checkClasseStmt.setDate(2, (java.sql.Date) date);
	        ResultSet rsClasse = checkClasseStmt.executeQuery();
	        if (rsClasse.next() && rsClasse.getInt(1) == 0) {
	            System.out.println("La classe con ID " + classeId + " non esiste.");
	            return;
	        }

	        // 2. Aggiungi la relazione azienda-classe
	        String insertQuery = "INSERT INTO azienda_classe (PARTITA_IVA, ID_CORSO, DATA_INIZIO) VALUES (?,?, ?)";
	        try (PreparedStatement insertStmt = con.prepareStatement(insertQuery)) {
	            insertStmt.setString(1, partitaIva);
	            insertStmt.setInt(2, classeId);
	            insertStmt.setDate(3, (java.sql.Date) date);
	            int rowsAffected = insertStmt.executeUpdate();

	            if (rowsAffected > 0) {
	                System.out.println("Azienda con ID " + partitaIva + " iscritta alla classe con ID " + classeId 
	                         + " alla data " + date);
	            } else {
	                System.out.println("Errore durante l'iscrizione dell'azienda.");
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

}
