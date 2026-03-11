package corsiFormazioneDAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;
import model.CorsoPersonalizzato;

public class CorsoPersonalizzatoDAO implements BaseDAO<CorsoPersonalizzato>{

	@Override
	public void create(CorsoPersonalizzato entity) {
	    // 1. Definisci la query per verificare se il CORSO PERSONALIZZATO esiste già
	    String checkQuery = "SELECT COUNT(*) FROM corso_personalizzato WHERE id_corso = ?";
	    
	    try (Connection con = DBConnection.create();
	         PreparedStatement checkStmt = con.prepareStatement(checkQuery)) {
	        
	        checkStmt.setInt(1, entity.getIdCorso());
	        ResultSet rs = checkStmt.executeQuery();
	        
	        if (rs.next() && rs.getInt(1) > 0) {
	            System.out.println("Il corso personalizzato esiste già nel database.");
	            return; // Se esiste, esci senza fare nulla
	        }
	        
	        String sql = "INSERT INTO corso_personalizzato (ID_CORSO, DATA_INIZIO, "
	                + "DATA_FINE, COSTO, TEST_DMA, TRASFERTI, PARTITA_IVA_FRUITRICE) VALUES (?, ?, ?, ?, ?, ?, ?)";
	        
	        try (PreparedStatement stmt = con.prepareStatement(sql)) {
	            stmt.setInt(1, entity.getIdCorso());
	            stmt.setDate(2, (Date) entity.getDataInizio());  
	            stmt.setDate(3, (Date) entity.getDataFine());    
	            stmt.setFloat(4, entity.getCosto());
	            stmt.setString(5, entity.getTestDma());
	            stmt.setInt(6, entity.getTrasferte());
	            stmt.setString(7, entity.getPartitaIvaFruitrice());
	            
	            int rowsAffected = stmt.executeUpdate();
	            if (rowsAffected > 0) {
	                System.out.println("Corso personalizzato inserito con successo!");
	            } else {
	                System.out.println("Inserimento fallito.");
	            }
	        }
	    } catch (SQLException e) {
	        System.out.println("Errore durante l'inserimento del corso personalizzato: " + e.getMessage());
	    }
	}

	@Override
	public CorsoPersonalizzato read(int id) {
		String sql = "SELECT * FROM corso_personalizzato WHERE ID_CORSO = ?";

        CorsoPersonalizzato corso = null;
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, id);  
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                corso = new CorsoPersonalizzato(	rs.getInt("ID_CORSO"),
                									rs.getDate("DATA_INIZIO"),
                									rs.getDate("DATA_FINE"),
                									rs.getFloat("COSTO"),
                									rs.getString("TEST_DMA"),
                									rs.getInt("TRASFERTI"),
                									rs.getString("PARTITA_IVA_FRUITRICE"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return corso;
	}

	@Override
	public List<CorsoPersonalizzato> readAll() {
		String sql = "SELECT * FROM corso_personalizzato";
        List<CorsoPersonalizzato> corsi = new ArrayList<>();
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CorsoPersonalizzato corso = new CorsoPersonalizzato(
                		rs.getInt("ID_CORSO"),
						rs.getDate("DATA_INIZIO"),
						rs.getDate("DATA_FINE"),
						rs.getFloat("COSTO"),
						rs.getString("TEST_DMA"),
						rs.getInt("TRASFERTI"),
						rs.getString("PARTITA_IVA_FRUITRICE"));
                		corsi.add(corso);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return corsi;
	}

	@Override
	public void update(CorsoPersonalizzato entity) {
		String sql = "UPDATE corso_a_catalogo SET ID_CORSO = ?, DATA_INIZIO = ?, "
                + "DATA_FINE = ?, COSTO = ?, TEST_DMA = ?, TRASFERTI = ?, PARTITA_IVA_FRUITRICE = ? WHERE ID_CORSO = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

        	stmt.setInt(1, entity.getIdCorso());
        	stmt.setDate(2, (Date) entity.getDataInizio());  
            stmt.setDate(3, (Date) entity.getDataFine());   
            stmt.setFloat(4, entity.getCosto());
            stmt.setString(5, entity.getTestDma());
            stmt.setInt(6, entity.getTrasferte());
            stmt.setString(7, entity.getPartitaIvaFruitrice());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
					
	}

	@Override
	public void delete(int id) {
		String sql = "DELETE FROM corso_personalizzato WHERE ID_CORSO = ?";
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public CorsoPersonalizzato read(String id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public double calcolaSpesaTotale(String partitaIva) throws SQLException {
	    String query = "SELECT SUM(COSTO) FROM corso_personalizzato WHERE PARTITA_IVA_FRUITRICE = ?";
	    Connection con = DBConnection.create();
	    try (PreparedStatement stmt = con.prepareStatement(query)) {
	        stmt.setString(1, partitaIva);
	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            return rs.getDouble(1);
	        }
	    }
	    return 0;
	}

}
