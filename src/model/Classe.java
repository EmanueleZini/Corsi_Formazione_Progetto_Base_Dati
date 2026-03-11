package model;


public class Classe {

	private int IdCorso;
	private java.sql.Date dataInizio;
	private java.sql.Date dataFine;
	private java.sql.Date dataScadenza;
	private String partitaIvaErogatrice;
	
	public Classe(int idCorso, java.sql.Date dataInizioclasse, java.sql.Date dataFineclasse, java.sql.Date dataScadenza2, String partitaIvaErogatrice) {
		super();
		IdCorso = idCorso;
		this.dataInizio = dataInizioclasse;
		this.dataFine = dataFineclasse;
		this.dataScadenza = dataScadenza2;
		this.partitaIvaErogatrice = partitaIvaErogatrice;
	}

	public int getIdCorso() {
		return IdCorso;
	}

	public void setIdCorso(int idCorso) {
		IdCorso = idCorso;
	}

	public java.sql.Date getDataInizio() {
		return dataInizio;
	}

	public void setDataInizio(java.sql.Date dataInizio) {
		this.dataInizio = dataInizio;
	}

	public java.sql.Date getDataFine() {
		return dataFine;
	}

	public void setDataFine(java.sql.Date dataFine) {
		this.dataFine = dataFine;
	}

	public java.sql.Date getDataScadenza() {
		return dataScadenza;
	}

	public void setDataScadenza(java.sql.Date dataScadenza) {
		this.dataScadenza = dataScadenza;
	}

	public String getPartitaIvaErogatrice() {
		return partitaIvaErogatrice;
	}

	public void setPartitaIvaErogatrice(String partitaIvaErogatrice) {
		this.partitaIvaErogatrice = partitaIvaErogatrice;
	}

	@Override
	public String toString() {
		return "Classe [IdCorso=" + IdCorso + ", dataInizio=" + dataInizio + ", dataFine=" + dataFine
				+ ", dataScadenza=" + dataScadenza + ", partitaIvaErogatrice=" + partitaIvaErogatrice + "]";
	}
	
	
	
}
