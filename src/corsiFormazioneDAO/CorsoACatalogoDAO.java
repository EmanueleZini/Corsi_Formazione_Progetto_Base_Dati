package corsiFormazioneDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import db.DBConnection;
import model.CorsoACatalogo;

public class CorsoACatalogoDAO implements BaseDAO<CorsoACatalogo>{

	@Override
	public void create(CorsoACatalogo entity) {
		
		    // 1. Definisci la query per verificare se il CORSO A CATALOGO con lo stesso TITOLONOME esiste già
		    String checkQuery = "SELECT COUNT(*) FROM corso_a_catalogo WHERE TITOLONOME = ?";
		    
		    Connection con = DBConnection.create();
		    try (PreparedStatement checkStmt = con.prepareStatement(checkQuery)) {
		        checkStmt.setString(1, entity.getTitoloNome()); // Usa il nuovo campo TITOLONOME
		        ResultSet rs = checkStmt.executeQuery();
		        
		        if (rs.next() && rs.getInt(1) > 0) {
		            System.out.println("Il corso a catalogo con questo titolo esiste già nel database.");
		            return; // Se esiste, esci senza fare nulla
		        }
		    } catch (SQLException e) {
		        System.out.println("Errore durante la verifica dell'esistenza del titolo: " + e.getMessage());
		        return; // In caso di errore, esci
		    }

		    // 2. Definisci la query per l'inserimento del corso a catalogo
		    String sql = "INSERT INTO corso_a_catalogo (ID, TITOLONOME, SETTORE, COSTO, ARGOMENTI) VALUES (?, ?, ?, ?, ?)";
		    try (Connection conn = DBConnection.create();
		         PreparedStatement stmt = conn.prepareStatement(sql)) {
		         
		        stmt.setInt(1, entity.getId());
		        stmt.setString(2, entity.getTitoloNome()); // Usa il nuovo campo TITOLONOME
		        stmt.setString(3, entity.getSettore());
		        stmt.setFloat(4, entity.getCosto());
		        stmt.setString(5, entity.getArgomenti());
		        stmt.executeUpdate();
		        
		        // 3. Esegui l'operazione di inserimento
		        int rowsAffected = stmt.executeUpdate();
		        
		        // 4. Controlla se l'inserimento è andato a buon fine
		        if (rowsAffected > 0) {
		            System.out.println("Corso a catalogo inserito con successo!");
		        } else {
		            System.out.println("Inserimento fallito.");
		        }
		    } catch (SQLException e) {
		        System.out.println("Errore durante l'inserimento del corso a catalogo: " + e.getMessage());
		    }
		}


	


	@Override
	public CorsoACatalogo read(int id) {
		String sql = "SELECT * FROM corso_a_catalogo WHERE ID = ?";

        CorsoACatalogo corso = null;
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, id);  
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                corso = new CorsoACatalogo(	rs.getInt("ID"),
                						rs.getString("SETTORE"),
                						rs.getFloat("COSTO"),
                						rs.getString("ARGOMENTI"),
                						rs.getString("TITOLONOME"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return corso;
	}

	@Override
	public List<CorsoACatalogo> readAll() {
		String sql = "SELECT * FROM corso_a_catalogo";
        List<CorsoACatalogo> corsi = new ArrayList<>();
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CorsoACatalogo corso = new CorsoACatalogo(
                		rs.getInt("ID"),
						rs.getString("SETTORE"),
						rs.getFloat("COSTO"),
						rs.getString("ARGOMENTI"),
						rs.getString("TITOLONOME"));
                		corsi.add(corso);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return corsi;
	}

	@Override
	public void update(CorsoACatalogo entity) {
		String sql = "UPDATE corso_a_catalogo SET ID = ?, SETTORE = ?, "
                + "COSTO = ?, ARGOMENTI = ?, TITOLONOME = ? WHERE ID = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

        	stmt.setInt(1, entity.getId());
            stmt.setString(2, entity.getSettore());
            stmt.setFloat(3, entity.getCosto());
            stmt.setString(4, entity.getArgomenti());
            stmt.setString(5, entity.getTitoloNome());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
				
	}

	@Override
	public void delete(int id) {
		String sql = "DELETE FROM corso_a_catalogo WHERE ID = ?";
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
	public CorsoACatalogo read(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	// Metodo per recuperare tutti i corsi a catalogo offerti da un'azienda erogatrice
	public List<CorsoACatalogo> getCorsiACatalogoPerAzienda(String partitaIVA) {
	    List<CorsoACatalogo> corsi = new ArrayList<>();
	    String query = "SELECT c.ID, c.SETTORE, c.COSTO, c.ARGOMENTI, c.TITOLO "
	                 + "FROM corso_a_catalogo c "
	                 + "JOIN classe cl ON c.ID = cl.ID_CORSO "
	                 + "WHERE cl.PARTITA_IVA_EROGATRICE = ?";
	    
	    try (Connection con = DBConnection.create(); 
	         PreparedStatement ps = con.prepareStatement(query)) {
	        ps.setString(1, partitaIVA);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                CorsoACatalogo corso = new CorsoACatalogo(
	                    rs.getInt("ID"),          // ID
	                    rs.getString("TITOLONOME"),   // Titolo
	                    rs.getFloat("COSTO"),     // Costo
	                    rs.getString("SETTORE"),  // Settore
	                    rs.getString("ARGOMENTI") // Argomenti
	                );
	                corsi.add(corso);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return corsi;
	}
	
	 // Metodo per ottenere il numero totale di discenti per ciascun corso a catalogo
    public Map<String, Integer> getNumeroDiscentiPerCorsoCatalogo() {
        Map<String, Integer> discentiPerCorso = new HashMap<>();
        String query = "SELECT c.TITOLO AS Corso, SUM(i.DIPENDENTI) AS Numero_Discenti " +
                       "FROM corso_a_catalogo c " +
                       "JOIN corso co ON c.ID = co.ID " +
                       "JOIN classe cl ON co.ID = cl.ID_CORSO " +
                       "JOIN iscrizione i ON cl.ID_CORSO = i.ID_CORSO AND cl.DATA_INIZIO = i.DATA_INIZIO " +
                       "GROUP BY c.TITOLO";

        // Utilizzo di try-with-resources per garantire che tutte le risorse vengano chiuse
        try (	Connection con = DBConnection.create();
        		PreparedStatement statement = con.prepareStatement(query);
        		ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                String titoloCorso = resultSet.getString("Corso");
                int numeroDiscenti = resultSet.getInt("Numero_Discenti");
                discentiPerCorso.put(titoloCorso, numeroDiscenti);
            }
        } catch (SQLException e) {
            e.printStackTrace();  // Log dell'errore
        }
        return discentiPerCorso;
    }
    
	public List<CorsoACatalogo> trovaCorsiConMaxUnaClasse() {
		String query = "SELECT c.ID_CORSO, c.SETTORE, c.COSTO, c.ARGOMENTI, c.TITOLONOME "
					 + "FROM corsi_a_catalogo c "
					 + "LEFT JOIN CLASSE cl ON c.ID_CORSO = cl.ID_CORSO "
					 + "GROUP BY c.ID_CORSO, c.TITOLO, c.DURATA, c.COSTO "
					 + "HAVING COUNT(cl.ID_CLASSE) <= 1;";

        List<CorsoACatalogo> corsi = new ArrayList<>();

        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CorsoACatalogo corso = new CorsoACatalogo(
                    rs.getInt("ID_CORSO"),
                    rs.getString("SETTORE"),
                    rs.getFloat("COSTO"),
                    rs.getString("ARGOMENTI"),
                    rs.getString("TITOLONOME"));
                corsi.add(corso);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return corsi;
    }

}
