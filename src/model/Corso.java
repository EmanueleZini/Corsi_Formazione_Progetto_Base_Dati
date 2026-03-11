package model;

public class Corso {

	private int id;
	private String descrizione;
	private int durata;
	private String tipo;
	private String modalita;
	private String titolo;
	
	public Corso(int id, String descrizione, int durata, String tipo, String modalita, String titolo) {
		super();
		this.id = id;
		this.descrizione = descrizione;
		this.durata = durata;
		this.tipo = tipo;
		this.modalita = modalita;
		this.titolo = titolo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public int getDurata() {
		return durata;
	}

	public void setDurata(int durata) {
		this.durata = durata;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getModalita() {
		return modalita;
	}

	public void setModalita(String modalita) {
		this.modalita = modalita;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	@Override
	public String toString() {
		return "Corso [id=" + id + ", descrizione=" + descrizione + ", durata=" + durata + ", tipo=" + tipo
				+ ", modalita=" + modalita + ", titolo=" + titolo + "]";
	}
}
