package model;


public class CorsoPersonalizzato {

	private int idCorso;
	private java.util.Date dataInizio;
	private java.util.Date dataFine;
	private float costo;
	private String testDma;
	private int trasferte;
	private String partitaIvaFruitrice;
	
	public CorsoPersonalizzato(int idCorso, java.util.Date dataInizio2, java.util.Date dataFine2, float costo, String testDma, int trasferte,
			String partitaIvaFruitrice) {
		super();
		this.idCorso = idCorso;
		this.dataInizio = dataInizio2;
		this.dataFine = dataFine2;
		this.costo = costo;
		this.testDma = testDma;
		this.trasferte = trasferte;
		this.partitaIvaFruitrice = partitaIvaFruitrice;
	}

	public int getIdCorso() {
		return idCorso;
	}

	public void setIdCorso(int idCorso) {
		this.idCorso = idCorso;
	}

	public java.util.Date getDataInizio() {
		return dataInizio;
	}

	public void setDataInizio(java.util.Date dataInizio2) {
		this.dataInizio = dataInizio2;
	}

	public java.util.Date getDataFine() {
		return dataFine;
	}

	public void setDataFine(java.util.Date dataFine) {
		this.dataFine = dataFine;
	}

	public float getCosto() {
		return costo;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public String getTestDma() {
		return testDma;
	}

	public void setTestDma(String testDma) {
		this.testDma = testDma;
	}

	public int getTrasferte() {
		return trasferte;
	}

	public void setTrasferte(int trasferte) {
		this.trasferte = trasferte;
	}

	public String getPartitaIvaFruitrice() {
		return partitaIvaFruitrice;
	}

	public void setPartitaIvaFruitrice(String partitaIvaFruitrice) {
		this.partitaIvaFruitrice = partitaIvaFruitrice;
	}

	@Override
	public String toString() {
		return "CorsoPersonalizzato [idCorso=" + idCorso + ", dataInizio=" + dataInizio + ", dataFine=" + dataFine
				+ ", costo=" + costo + ", testDma=" + testDma + ", trasferte=" + trasferte + ", partitaIvaFruitrice="
				+ partitaIvaFruitrice + "]";
	}
	
	
}
