package corsiFormazioneDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;
import model.AziendaErogatrice;

public class AziendaErogatriceDAO implements BaseDAO<AziendaErogatrice>{

	@Override
	public void create(AziendaErogatrice azienda) {
		// 1. Definisci la query per verificare se la partitaIva esiste già
        String checkQuery = "SELECT COUNT(*) FROM azienda_erogatrice WHERE PARTITA_IVA = ?";
        
		try (        Connection con = DBConnection.create();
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
        
    	String sql = "INSERT INTO azienda_erogatrice (PARTITA_IVA, NUMERO_DIPENDENTI, "
                + "MISSION, TIPO, NOME, SEDE_LEGALE, RICAVI_TOTALI) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, azienda.getPartitaIva());
            stmt.setInt(2, azienda.getNumDipendenti());
            stmt.setString(3, azienda.getMission());
            stmt.setString(4, azienda.getTipo());
            stmt.setString(5, azienda.getNome());
            stmt.setString(6, azienda.getSedeLegale());
            stmt.setFloat(7, azienda.getRicaviTotali());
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
	public AziendaErogatrice read(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AziendaErogatrice> readAll() {
		String sql = "SELECT * FROM azienda_erogatrice";
        List<AziendaErogatrice> aziende = new ArrayList<>();
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                AziendaErogatrice azienda = new AziendaErogatrice(
                    rs.getString("PARTITA_IVA"),
                    rs.getInt("NUMERO_DIPENDENTI"),
                    rs.getString("MISSION"),
                    rs.getString("TIPO"),
                    rs.getString("NOME"),
                    rs.getString("SEDE_LEGALE"),
                    rs.getFloat("RICAVI_TOTALI"));
                aziende.add(azienda);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return aziende;
	}

    @Override
    public void update(AziendaErogatrice azienda) {
         String sql = "UPDATE azienda_erogatrice SET PARTITA_IVA = ?, NUMERO_DIPENDENTI = ?, "
                    + "MISSION = ?, TIPO = ?, NOME = ?, SEDE_LEGALE = ?, RICAVI_TOTALI = ? WHERE PARTITA_IVA = ?";
	        try (Connection conn = DBConnection.create();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {

	            stmt.setString(1, azienda.getPartitaIva());
	            stmt.setInt(2, azienda.getNumDipendenti());
	            stmt.setString(3, azienda.getMission());
	            stmt.setString(4, azienda.getTipo());
	            stmt.setString(5, azienda.getNome());
	            stmt.setString(6, azienda.getSedeLegale());
	            stmt.setFloat(7, azienda.getRicaviTotali());
	            stmt.setString(8, azienda.getPartitaIva()); // La partitaIva serve anche per identificare l'azienda da aggiornare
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
    public void delete(String partitaIva) {
        String sql = "DELETE FROM azienda_erogatrice WHERE PARTITA_IVA = ?";
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, partitaIva);  // partitaIva come parametro per la cancellazione
            stmt.executeUpdate();
        } 	catch (SQLException e) {
            	e.printStackTrace();
        	}
	}

	@Override
	public AziendaErogatrice read(String partitaIva) {
		String sql = "SELECT * FROM azienda_erogatrice WHERE PARTITA_IVA = ?";

        AziendaErogatrice azienda = null;
        try (Connection conn = DBConnection.create();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, partitaIva);  // Usato String per partitaIva
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                azienda = new AziendaErogatrice(rs.getString("PARTITA_IVA"), 
                                                rs.getInt("NUMERO_DIPENDENTI"), 
                                                rs.getString("MISSION"), 
                                                rs.getString("TIPO"), 
                                                rs.getString("NOME"),
                                                rs.getString("SEDE_LEGALE"),
                								rs.getFloat("RICAVI_TOTALI"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return azienda;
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

	 // Metodo per ottenere tutte le aziende erogatrici non impegnate in corsi personalizzati
    public List<AziendaErogatrice> getAziendeNonImpegnateInCorsiPersonalizzati() {
        List<AziendaErogatrice> aziende = new ArrayList<>();
        String query = "SELECT * FROM AZIENDA_EROGATRICE WHERE PARTITA_IVA NOT IN (" +
                "SELECT DISTINCT PARTITA_IVA_FRUITRICE FROM CORSO_PERSONALIZZATO" +
                ")";
        try (Connection con = DBConnection.create();
        		PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                AziendaErogatrice azienda = new AziendaErogatrice(
                rs.getString("PARTITA_IVA"),
                rs.getInt("NUMERO_DIPENDENTI"),
                rs.getString("MISSION"),
                rs.getString("TIPO"),
                rs.getString("NOME"),
                rs.getString("SEDE_LEGALE"),
                rs.getFloat("RICAVI_TOTALI"));
                aziende.add(azienda);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return aziende;
    }   	
    
    private static final String QUERY_RICAVI_TOTALI = "SELECT " +
            "c.PARTITA_IVA_EROGATRICE, " +
            "SUM( " +
            "COALESCE(cp.COSTO, 0) + " +
            "COALESCE(cc.COSTO * i.DIPENDENTI, 0) " +
            ") AS RICAVI_TOTALI " +
            "FROM classe c " +
            "LEFT JOIN corso_personalizzato cp ON c.ID_CORSO = cp.ID_CORSO " +
            "LEFT JOIN corso_a_catalogo cc ON c.ID_CORSO = cc.ID " +
            "LEFT JOIN ISCRIZIONE i ON c.ID_CORSO = i.ID_CORSO AND c.DATA_INIZIO = i.DATA_INIZIO " +
            "GROUP BY c.PARTITA_IVA_EROGATRICE";

        public List<AziendaErogatrice> calcolaRicaviTotali() throws SQLException {
            List<AziendaErogatrice> listaRicavi = new ArrayList<>();

            try (	Connection con = DBConnection.create();
            		PreparedStatement preparedStatement = con.prepareStatement(QUERY_RICAVI_TOTALI);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {
                    String partitaIva = resultSet.getString("PARTITA_IVA_EROGATRICE");
                    int numDipendenti = resultSet.getInt("NUMERO_DIPENDENTI");
                	String mission = resultSet.getString("MISSION");
                	String tipo = resultSet.getString("TIPO");
                	String nome = resultSet.getString("NOME");
                	String sedeLegale = resultSet.getString("SEDE_LEGALE");
                    float ricaviTotali = resultSet.getFloat("RICAVI_TOTALI");

                    listaRicavi.add(new AziendaErogatrice(partitaIva, numDipendenti, mission, tipo, nome, sedeLegale, ricaviTotali));
                }
            }

            return listaRicavi;
        }
    
}
