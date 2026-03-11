package model;

public class CorsoACatalogo {
	
	private int id;
	private String settore;
	private float costo;
	private String argomenti;
	private String titoloNome;
	
	public CorsoACatalogo(int id, String settore, float costo, String argomenti, String titoloNome) {
		super();
		this.id = id;
		this.settore = settore;
		this.costo = costo;
		this.argomenti = argomenti;
		this.setTitoloNome(titoloNome);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSettore() {
		return settore;
	}

	public void setSettore(String settore) {
		this.settore = settore;
	}

	public float getCosto() {
		return costo;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public String getArgomenti() {
		return argomenti;
	}

	public void setArgomenti(String argomenti) {
		this.argomenti = argomenti;
	}

	public String getTitoloNome() {
		return titoloNome;
	}

	public void setTitoloNome(String titoloNome) {
		this.titoloNome = titoloNome;
	}

	@Override
	public String toString() {
		return "CorsoACatalogo [id=" + id + ", settore=" + settore + ", costo=" + costo + ", argomenti=" + argomenti
				+ ", titoloNome=" + titoloNome + "]";
	}
	
	
	
}
