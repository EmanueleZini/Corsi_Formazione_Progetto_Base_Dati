package corsiFormazioneDAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import db.DBConnection;
import model.Classe;
import model.CorsoACatalogo;

public class ClasseDAO implements BaseDAO<Classe>{

	@Override
	public void create(Classe entity) {
		// 1. Definisci la query per verificare se la CLASSE esiste già
        String checkQuery = "SELECT COUNT(*) FROM classe WHERE ID_CORSO = ? AND DATA_INIZIO = ?";
        
        
		try (Connection con = DBConnection.create();
				PreparedStatement checkStmt = con.prepareStatement(checkQuery)) {
			checkStmt.setInt(1, entity.getIdCorso());
            checkStmt.setDate(2, (Date) entity.getDataInizio());
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("La classe già esiste!");
                return; // Se esiste, esci senza fare nulla
            }
        } catch (SQLException e) {
            System.out.println("Errore durante la verifica dell'esistenza: " + e.getMessage());
            return; // In caso di errore, esci
        }
        
    	String sql = "INSERT INTO classe (ID_CORSO, DATA_INIZIO, "
                + "DATA_FINE, DATA_SCADENZA, PARTITA_IVA_EROGATRICE) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
        	stmt.setInt(1, entity.getIdCorso());
        	stmt.setDate(2, entity.getDataInizio());
        	stmt.setDate(3, entity.getDataFine());
        	stmt.setDate(4, entity.getDataScadenza());
        	stmt.setString(5, entity.getPartitaIvaErogatrice());
            stmt.executeUpdate();
            // 3. Esegui l'operazione di inserimento
            int rowsAffected = stmt.executeUpdate();

            // 4. Controlla se l'inserimento è andato a buon fine
            if (rowsAffected > 0) {
            System.out.println("Classe inserita con successo!");
            } 	else {
            		System.out.println("Inserimento fallito.");
            	}
        	} catch (SQLException e) {
        		System.out.println("Errore durante l'inserimento della classe: " + e.getMessage());
        	}		
	}

	
	public Classe read(int id, String DataInizio) {
		String sql = "SELECT * FROM classe WHERE ID = ? AND DATA_INIZIO = ?";

        Classe classe1 = null;
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, id);  
            stmt.setString(2, DataInizio);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                classe1 = new Classe(	rs.getInt("ID"),
                						rs.getDate("DATA_INIZIO"),
                						rs.getDate("DATA_FINE"),
                						rs.getDate("DATA_SCADENZA"),
                						rs.getString("PARTITA_IVA_EROGATRICE"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return classe1;
	}

	@Override
	public List<Classe> readAll() {
		String sql = "SELECT * FROM classe";
        List<Classe> classi = new ArrayList<>();
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Classe classe1 = new Classe(
                    rs.getInt("ID"),
                    rs.getDate("DATA_INIZIO"),
                    rs.getDate("DATA_FINE"),
                    rs.getDate("DATA_SCADENZA"),
                    rs.getString("PARTITA_IVA_EROGATRICE"));
                classi.add(classe1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return classi;
	}

	@Override
	public void update(Classe entity) {
		String sql = "UPDATE classe SET classe ID_CORSO = ?, DATA_INIZIO = ?, "
                + "DATA_FINE = ?, DATA_SCADENZA = ?, PARTITA_IVA_EROGATRICE = ? WHERE ID = ? AND DATA_INIZIO = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

        	stmt.setInt(1, entity.getIdCorso());
        	stmt.setDate(2, entity.getDataInizio());
        	stmt.setDate(3, entity.getDataFine());
        	stmt.setDate(4, entity.getDataScadenza());
        	stmt.setString(5, entity.getPartitaIvaErogatrice());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
		
	}

	@Override
	public void delete(int id) {
		String sql = "DELETE FROM classe WHERE ID = ? AND DATA_INIZIO = ?";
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
	public Classe read(String id) {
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
	
	// Metodo per ottenere il ricavo totale per ogni classe (solo corsi a catalogo)
    public List<Map<String, Object>> getRicavoPerClasse() throws SQLException {
        List<Map<String, Object>> risultati = new ArrayList<>();
        
        String query = "SELECT c.TITOLO, cl.DATA_INIZIO, cl.DATA_FINE, ae.NOME AS NOME_AZIENDA_EROGATRICE, " +
                       "SUM(ca.COSTO * i.DIPENDENTI) AS RICAVO " +
                       "FROM CLASSE cl " +
                       "JOIN corso c ON c.ID = cl.ID_CORSO " +
                       "JOIN corso_a_catalogo ca ON c.ID = ca.ID " +
                       "JOIN azienda_erogatrice ae ON cl.PARTITA_IVA_EROGATRICE = ae.PARTITA_IVA " +
                       "JOIN ISCRIZIONE i ON cl.ID_CORSO = i.ID_CORSO AND cl.DATA_INIZIO = i.DATA_INIZIO " +
                       "WHERE ca.ID IS NOT NULL " + // Considera solo i corsi a catalogo
                       "GROUP BY c.TITOLO, cl.DATA_INIZIO, cl.DATA_FINE, ae.NOME";

        try (	Connection con = DBConnection.create();
        		Statement stmt = con.createStatement(); 
        		ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Map<String, Object> ricavo = new HashMap<>();
                ricavo.put("TitoloCorso", rs.getString("TITOLO"));
                ricavo.put("DataInizio", rs.getDate("DATA_INIZIO"));
                ricavo.put("DataFine", rs.getDate("DATA_FINE"));
                ricavo.put("NomeAzienda", rs.getDate("NOME_AZIENDA_EROGATRICE"));
                ricavo.put("RicavoTotale", rs.getDouble("RICAVO"));

                // Aggiungi il risultato alla lista
                risultati.add(ricavo);
            }
        }
        
        return risultati;
    }


	@Override
	public Classe read(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
