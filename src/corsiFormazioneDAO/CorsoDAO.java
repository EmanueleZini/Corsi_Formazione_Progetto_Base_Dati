package corsiFormazioneDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;
import model.Corso;

public class CorsoDAO implements BaseDAO<Corso>{

	@Override
	public void create(Corso entity) {
		// 1. Definisci la query per verificare se il CORSO esiste già
        String checkQuery = "SELECT COUNT(*) FROM corso WHERE ID = ?";
        
		try (        Connection con = DBConnection.create();
					PreparedStatement checkStmt = con.prepareStatement(checkQuery)) {
            checkStmt.setInt(1, entity.getId());
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("Il corso a catalogo esiste già nel database.");
                return; // Se esiste, esci senza fare nulla
            }
        } catch (SQLException e) {
            System.out.println("Errore durante la verifica dell'esistenza: " + e.getMessage());
            return; // In caso di errore, esci
        }
        
    	String sql = "INSERT INTO corso_a_catalogo (ID, DESCRIZIONE, DURATA, TIPO, MODALITA, TITOLO) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, entity.getId());
            stmt.setString(2, entity.getDescrizione());
            stmt.setInt(3, entity.getDurata());
            stmt.setString(4, entity.getTipo());
            stmt.setString(5, entity.getModalita());
            stmt.setString(6, entity.getTitolo());
            stmt.executeUpdate();
            // 3. Esegui l'operazione di inserimento
            int rowsAffected = stmt.executeUpdate();

            // 4. Controlla se l'inserimento è andato a buon fine
            if (rowsAffected > 0) {
            System.out.println("Corso inserito con successo!");
            } 	else {
            		System.out.println("Inserimento fallito.");
            	}
        	} catch (SQLException e) {
        		System.out.println("Errore durante l'inserimento del corso: " + e.getMessage());
        	}		
	}

	@Override
	public Corso read(int id) {
		String sql = "SELECT * FROM corso WHERE ID = ?";

        Corso corso1 = null;
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, id);  
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                corso1 = new Corso(	rs.getInt("ID"),
                					rs.getString("DESCRIZIONE"),
                					rs.getInt("DURATA"),
									rs.getString("TIPO"),
									rs.getString("MODALITA"),
									rs.getString("TITOLO"));

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return corso1;
	}

	@Override
	public List<Corso> readAll() {
		String sql = "SELECT * FROM corso";
        List<Corso> corsi = new ArrayList<>();
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Corso corso1 = new Corso(
                		rs.getInt("ID"),
    					rs.getString("DESCRIZIONE"),
    					rs.getInt("DURATA"),
						rs.getString("TIPO"),
						rs.getString("MODALITA"),
						rs.getString("TITOLO"));;
                		corsi.add(corso1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return corsi;
	}

	@Override
	public void update(Corso entity) {
		String sql = "UPDATE corso SET ID = ?, DESCRIZIONE = ?, "
                + "DURATA = ?, TIPO = ?, MODALITA = ?, TITOLO = ? WHERE ID = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

        	stmt.setInt(1, entity.getId());
            stmt.setString(2, entity.getDescrizione());
            stmt.setInt(3, entity.getDurata());
            stmt.setString(4, entity.getTipo());
            stmt.setString(5, entity.getModalita());
            stmt.setString(6, entity.getTitolo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }		
	}

	@Override
	public void delete(int id) {
		String sql = "DELETE FROM corso WHERE ID = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, id);  // partitaIva come parametro per la cancellazione
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }			
	}

	@Override
	public void delete(String id) {
			
	}

	@Override
	public Corso read(String id) {
		// TODO Auto-generated method stub
		return null;
	}

}
