package corsiFormazioneDAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;
import model.Docente;

public class DocenteDAO implements BaseDAO<Docente>{

	@Override
	public void create(Docente entity) {
		// 1. Definisci la query per verificare se il DOCENTE esiste già
        String checkQuery = "SELECT COUNT(*) FROM docente WHERE cf_docente = ?";
        
        
		try (	Connection con = DBConnection.create();
				PreparedStatement checkStmt = con.prepareStatement(checkQuery)) {
            checkStmt.setString(1, entity.getCodiceFiscale());
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("Il docente esiste già nel database.");
                return; // Se esiste, esci senza fare nulla
            }
        } catch (SQLException e) {
            System.out.println("Errore durante la verifica dell'esistenza: " + e.getMessage());
            return; // In caso di errore, esci
        }
        
    	String sql = "INSERT INTO docente (cf_docente, NOME, "
                + "COGNOME, TIPO_CONTRATTO, DATA_ASSUNZIONE) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, entity.getCodiceFiscale());
            stmt.setString(2, entity.getNome());
            stmt.setString(3, entity.getCognome());
            stmt.setString(4, entity.getTipoContratto());
            stmt.setDate(5, entity.getDataAssunzione());
            stmt.executeUpdate();
            // 3. Esegui l'operazione di inserimento
            int rowsAffected = stmt.executeUpdate();

            // 4. Controlla se l'inserimento è andato a buon fine
            if (rowsAffected > 0) {
            System.out.println("Docente inserito con successo!");
            } 	else {
            		System.out.println("Inserimento fallito.");
            	}
        	} catch (SQLException e) {
        		System.out.println("Errore durante l'inserimento del docente: " + e.getMessage());
        	}		
	}

	@Override
	public Docente read(String cf) {
		String sql = "SELECT * FROM docente WHERE cf_docente = ?";

        Docente docente = null;
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, cf);  
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                docente = new Docente(rs.getString("CF_DOCENTE"), 
                                               rs.getString("NOME"), 
                                               rs.getString("COGNOME"), 
                                               rs.getString("TIPO_CONTRATTO"), 
                                               rs.getDate("DATA_ASSUNZIONE"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return docente;
	}

	@Override
	public List<Docente> readAll() {
		String sql = "SELECT * FROM docente";
        List<Docente> docenti = new ArrayList<>();
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Docente docente = new Docente(
                		rs.getString("CF_DOCENTE"), 
                        rs.getString("NOME"), 
                        rs.getString("COGNOME"), 
                        rs.getString("TIPO_CONTRATTO"), 
                        rs.getDate("DATA_ASSUNZIONE"));
                docenti.add(docente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return docenti;
	}

	@Override
	public void update(Docente entity) {
		String sql = "UPDATE docente SET cf_docente = ?, NOME = ?, "
                + "COGNOME = ?, TIPO_CONTRATTO = ?, DATA_ASSUNZIONE = ? WHERE CF_DOCENTE = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

        	stmt.setString(1, entity.getCodiceFiscale());
            stmt.setString(2, entity.getNome());
            stmt.setString(3, entity.getCognome());
            stmt.setString(4, entity.getTipoContratto());
            stmt.setDate(5, entity.getDataAssunzione());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }		
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(String id) {
	    String sql = "DELETE FROM docente WHERE cf_docente = ?";
	    try (Connection conn = DBConnection.create();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        
	        stmt.setString(1, id);  
	        stmt.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } 
	}

	@Override
	public Docente read(int id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	// Metodo per contare i corsi personalizzati di un docente
	public int contaCorsiDocente(String codiceFiscale) {
	    String sql = "SELECT COUNT(*) FROM corso_personalizzato WHERE cf_docente = ?";
	    try (Connection conn = DBConnection.create();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        
	        stmt.setString(1, codiceFiscale);
	        ResultSet rs = stmt.executeQuery();
	        
	        if (rs.next()) {
	            return rs.getInt(1); // Restituisce il numero di corsi
	        }
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return 0;
	}
	
	public void modificaDocenteCorsoPersonalizzato(String codiceFiscaleDocente, int idCorso, Date dataInizioClasse) throws SQLException {
	    // Verifica se il docente esiste
	    Docente docente = this.read(codiceFiscaleDocente); // Usa l'istanza corrente di DocenteDAO
	    if (docente == null) {
	        throw new IllegalArgumentException("Docente non trovato.");
	    }

	    // Verifica se il corso personalizzato esiste
	    if (!esisteCorsoPersonalizzato(idCorso, dataInizioClasse)) {
	        throw new IllegalArgumentException("Corso personalizzato non trovato.");
	    }

	    // Modifica l'assegnazione del docente al corso
	    // Interagire con la tabella ASSEGNAZIONE
	    modificaAssegnazioneDocente(codiceFiscaleDocente, idCorso, dataInizioClasse);
	}


	private boolean esisteCorsoPersonalizzato(int idCorso, Date dataInizioClasse) throws SQLException {
	    String sql = "SELECT COUNT(*) FROM corso_personalizzato WHERE ID_CORSO = ? AND DATA_INIZIO = ?";
	    try (Connection conn = DBConnection.create();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        stmt.setInt(1, idCorso);
	        stmt.setDate(2, dataInizioClasse);
	        ResultSet rs = stmt.executeQuery();
	        return rs.next() && rs.getInt(1) > 0;
	    }
	}

	public void modificaAssegnazioneDocente(String codiceFiscaleDocente, int idCorso, Date dataInizioClasse) throws SQLException {
	    // SQL per aggiornare l'assegnazione del docente a un corso
	    String sql = "UPDATE assegnazione SET DATA_INIZIO = ? WHERE cf_docente = ? AND ID_CORSO = ?";

	    try (Connection conn = DBConnection.create();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        // Imposta i parametri
	        stmt.setDate(1, dataInizioClasse);
	        stmt.setString(2, codiceFiscaleDocente);
	        stmt.setInt(3, idCorso);

	        // Esegui l'aggiornamento
	        int rowsAffected = stmt.executeUpdate();
	        if (rowsAffected > 0) {
	            System.out.println("Assegnazione del docente aggiornata con successo!");
	        } else {
	            System.out.println("Nessuna assegnazione trovata per il docente e il corso specificati.");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw new SQLException("Errore durante la modifica dell'assegnazione del docente.");
	    }
	}

	public boolean verificaLimiteCorsiPersonalizzati(String codiceFiscale) {
	    String sql = "SELECT COUNT(*) FROM ASSEGNAZIONE a " +
	                 "JOIN CLASSE c ON a.ID_CORSO = c.ID_CORSO " +
	                 "WHERE a.cf_docente = ? AND c.DATA_INIZIO >= CURDATE()";
	    try (Connection conn = DBConnection.create();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setString(1, codiceFiscale);
	        ResultSet rs = stmt.executeQuery();
	        
	        if (rs.next()) {
	            int count = rs.getInt(1);
	            return count < 3;  
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	
    // Metodo per verificare la possibilità di assegnare un docente a un corso
    public String verificaPossibilitaAssegnazione(String cfDocente, int idCorso) {
        String result = "Impossibile";
        
        try (Connection conn = DBConnection.create()) {

            // Verifica il numero di corsi personalizzati a cui il docente è assegnato
            String queryCorsiPersonalizzati = "SELECT COUNT(*) AS NUMERO_CORSI_PERSONALIZZATI " +
                                              "FROM ASSEGNAZIONE A " +
                                              "JOIN classe C ON A.ID_CORSO = C.ID_CORSO " +
                                              "WHERE A.cf_docente = ? " +
                                              "AND C.DATA_FINE >= CURDATE();";

            try (PreparedStatement stmt = conn.prepareStatement(queryCorsiPersonalizzati)) {
                stmt.setString(1, cfDocente);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next() && rs.getInt("NUMERO_CORSI_PERSONALIZZATI") < 3) {
                        // Verifica se il docente è già assegnato al corso specifico
                        String queryDisponibilitaDocente = "SELECT CASE " +
                                                           "WHEN COUNT(*) = 0 THEN 'Disponibile' " +
                                                           "ELSE 'Già Assegnato' " +
                                                           "END AS DISPONIBILITA_DOCENTE " +
                                                           "FROM ASSEGNAZIONE " +
                                                           "WHERE cf_docente = ? " +
                                                           "AND ID_CORSO = ?";

                        try (PreparedStatement stmt2 = conn.prepareStatement(queryDisponibilitaDocente)) {
                            stmt2.setString(1, cfDocente);
                            stmt2.setInt(2, idCorso);

                            try (ResultSet rs2 = stmt2.executeQuery()) {
                                if (rs2.next()) {
                                    result = rs2.getString("DISPONIBILITA_DOCENTE");
                                }
                            }
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    
 // Metodo per verificare i tutor non coinvolti in corsi
    public List<String> getTutorNonCoinvolti() {
        List<String> tutorNonCoinvolti = new ArrayList<>();
        String query = "SELECT D.CF_DOCENTE " + // Selezioniamo il codice fiscale dei docenti
                       "FROM docente D " + 
                       "LEFT JOIN classe C ON D.CF_DOCENTE = C.CF_DOCENTE " + // Join con la tabella CLASSE
                       "WHERE C.cf_docente IS NULL"; // Cerchiamo quelli che non hanno alcuna classe assegnata
        
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                tutorNonCoinvolti.add(rs.getString("CF_DOCENTE")); // Aggiungiamo i CF dei docenti non coinvolti
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return tutorNonCoinvolti; // Restituiamo la lista dei tutor non coinvolti
    }
    
    public Docente trovaDocentePiuImpegnato() {
        String query = "SELECT d.CF_DOCENTE, d.NOME, d.COGNOME, d.TIPO_CONTRATTO, d.DATA_ASSUNZIONE, COUNT(*) AS NUMERO_CORSI " +
                       "FROM DOCENTE d " +
                       "JOIN ASSEGNAZIONE a ON d.CF_DOCENTE = a.CF_DOCENTE " +
                       "GROUP BY d.CF_DOCENTE, d.NOME, d.COGNOME, d.TIPO_CONTRATTO, d.DATA_ASSUNZIONE " +
                       "ORDER BY NUMERO_CORSI DESC " +
                       "LIMIT 1;";

        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return new Docente(
                    rs.getString("CF_DOCENTE"),
                    rs.getString("NOME"),
                    rs.getString("COGNOME"),
                    rs.getString("TIPO_CONTRATTO"),
                    rs.getDate("DATA_ASSUNZIONE"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // Nessun docente trovato
    }


}


