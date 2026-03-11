package model;


public class Docente {

	private String codiceFiscale;
	private String nome;
	private String cognome;
	private String tipoContratto;
	private java.sql.Date dataAssunzione;
	
	public Docente(String codiceFiscale, String nome, String cognome, String tipoContratto, java.sql.Date dataAssunzione2) {
		super();
		this.codiceFiscale = codiceFiscale;
		this.nome = nome;
		this.cognome = cognome;
		this.tipoContratto = tipoContratto;
		this.dataAssunzione = dataAssunzione2;
	}

	public String getCodiceFiscale() {
		return codiceFiscale;
	}

	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getTipoContratto() {
		return tipoContratto;
	}

	public void setTipoContratto(String tipoContratto) {
		this.tipoContratto = tipoContratto;
	}

	public java.sql.Date getDataAssunzione() {
		return dataAssunzione;
	}

	public void setDataAssunzione(java.sql.Date dataAssunzione) {
		this.dataAssunzione = dataAssunzione;
	}

	@Override
	public String toString() {
		return "Docente [codiceFiscale=" + codiceFiscale + ", nome=" + nome + ", cognome=" + cognome
				+ ", tipoContratto=" + tipoContratto + ", dataAssunzione=" + dataAssunzione + "]";
	}
	
	
}
