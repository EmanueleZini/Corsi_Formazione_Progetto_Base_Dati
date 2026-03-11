package corsiFormazioneDAO;

import java.util.List;
import java.util.Map;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

import model.AziendaFruitrice;
import db.DBConnection;

public class AziendaFruitriceDAO implements BaseDAO<AziendaFruitrice> {

    @Override
    public void create(AziendaFruitrice azienda) {
    	
    	// 1. Definisci la query per verificare se la partitaIva esiste già
        String checkQuery = "SELECT COUNT(*) FROM azienda_fruitrice WHERE PARTITA_IVA = ?";
        
        
		try (Connection con = DBConnection.create();
				PreparedStatement checkStmt = con.prepareStatement(checkQuery)) {
            checkStmt.setString(1, azienda.getPartitaIva());
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("La partita Iva esiste già nel database.");
                return; // Se esiste, esci senza fare nulla
            }
        } catch (SQLException e) {
            System.out.println("Errore durante la verifica dell'esistenza: " + e.getMessage());
            return; // In caso di errore, esci
        }
        
    	String sql = "INSERT INTO azienda_fruitrice (PARTITA_IVA, NUMERO_DIPENDENTI, "
                + "MISSION, TIPO, NOME, SEDE_LEGALE) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, azienda.getPartitaIva());
            stmt.setInt(2, azienda.getNumDipendenti());
            stmt.setString(3, azienda.getMission());
            stmt.setString(4, azienda.getTipo());
            stmt.setString(5, azienda.getNome());
            stmt.setString(6, azienda.getSedeLegale());
            stmt.executeUpdate();
            // 3. Esegui l'operazione di inserimento
            int rowsAffected = stmt.executeUpdate();

            // 4. Controlla se l'inserimento è andato a buon fine
            if (rowsAffected > 0) {
            System.out.println("Azienda inserita con successo!");
            } 	else {
            		System.out.println("Inserimento fallito.");
            	}
        	} catch (SQLException e) {
        		System.out.println("Errore durante l'inserimento dell'azienda: " + e.getMessage());
        	}
    }

    @Override
    public AziendaFruitrice read(String partitaIva) {
    	String sql = "SELECT * FROM azienda_fruitrice WHERE PARTITA_IVA = ?";

        AziendaFruitrice azienda = null;
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, partitaIva);  // Usato String per partitaIva
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                azienda = new AziendaFruitrice(rs.getString("PARTITA_IVA"), 
                                               rs.getInt("NUMERO_DIPENDENTI"), 
                                               rs.getString("MISSION"), 
                                               rs.getString("TIPO"), 
                                               rs.getString("NOME"),
                                               rs.getString("SEDE_LEGALE"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return azienda;
    }

    @Override
    public List<AziendaFruitrice> readAll() {
        String sql = "SELECT * FROM azienda_fruitrice";
        List<AziendaFruitrice> aziende = new ArrayList<>();
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                AziendaFruitrice azienda = new AziendaFruitrice(
                    rs.getString("PARTITA_IVA"),
                    rs.getInt("NUMERO_DIPENDENTI"),
                    rs.getString("MISSION"),
                    rs.getString("TIPO"),
                    rs.getString("NOME"),
                    rs.getString("SEDE_LEGALE")
                );
                aziende.add(azienda);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return aziende;
    }


    @Override
    public void update(AziendaFruitrice azienda) {
        String sql = "UPDATE azienda_fruitrice SET PARTITA_IVA = ?, NUMERO_DIPENDENTI = ?, "
                + "MISSION = ?, TIPO = ?, NOME = ?, SEDE_LEGALE = ? WHERE PARTITA_IVA = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, azienda.getPartitaIva());
            stmt.setInt(2, azienda.getNumDipendenti());
            stmt.setString(3, azienda.getMission());
            stmt.setString(4, azienda.getTipo());
            stmt.setString(5, azienda.getNome());
            stmt.setString(6, azienda.getSedeLegale());
            stmt.setString(7, azienda.getPartitaIva()); // La partitaIva serve anche per identificare l'azienda da aggiornare
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void delete(String partitaIva) {
    	String sql = "DELETE FROM azienda_fruitrice WHERE PARTITA_IVA = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, partitaIva);  // partitaIva come parametro per la cancellazione
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	@Override
	public AziendaFruitrice read(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		
	}
	
	public boolean esisteAzienda(String partitaIva) throws SQLException {
	    String query = "SELECT COUNT(*) FROM azienda_fruitrice WHERE PARTITA_IVA = ?";
	    try (	    Connection con = DBConnection.create();
	    			PreparedStatement stmt = con.prepareStatement(query)) {
	        stmt.setString(1, partitaIva);
	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }
	    }
	    return false;
	}

	// Metodo per ottenere la classifica delle aziende in base ai corsi richiesti
	public List<Map<String, Object>> getClassificaAziende() throws SQLException {
		
        List<Map<String, Object>> classifica = new ArrayList<>();
        
        String query = "SELECT AF.NOME AS Nome_Azienda, AF.PARTITA_IVA, COUNT(DISTINCT I.ID_CORSO) + COUNT(DISTINCT CP.ID_CORSO) AS Numero_Servizi "
                     + "FROM azienda_fruitrice AF "
                     + "LEFT JOIN ISCRIZIONE I ON AF.PARTITA_IVA = I.PARTITA_IVA "
                     + "LEFT JOIN corso_personalizzato CP ON AF.PARTITA_IVA = CP.PARTITA_IVA_FRUITRICE "
                     + "GROUP BY AF.PARTITA_IVA, AF.NOME "
                     + "ORDER BY Numero_Servizi DESC";
        

        try (	Connection con = DBConnection.create();
        		Statement stmt = con.createStatement(); 
        		ResultSet rs = stmt.executeQuery(query)) { 
        

        	while (rs.next()) {
                String nomeAzienda = rs.getString("NOME");
                String partitaIva = rs.getString("PARTITA_IVA");
                int numeroServizi = rs.getInt("Numero_servizi");

                Map<String, Object> aziendaData = new HashMap<>();
                aziendaData.put("NomeAzienda", nomeAzienda);
                aziendaData.put("PartitaIva", partitaIva);
                aziendaData.put("numeroServizi", numeroServizi);

                classifica.add(aziendaData); 
                }
        }

        return classifica;
    }

}

