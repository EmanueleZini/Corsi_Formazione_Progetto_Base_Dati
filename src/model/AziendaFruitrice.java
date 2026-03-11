package model;

public class AziendaFruitrice {

	private String partitaIva;
	private int numDipendenti;
	private String mission;
	private String tipo;
	private String nome;
	private String sedeLegale;
	
	public AziendaFruitrice(String partitaIva, int numDipendenti, String mission, String tipo, String nome,
			String sedeLegale) {
		super();
		this.partitaIva = partitaIva;
		this.numDipendenti = numDipendenti;
		this.mission = mission;
		this.tipo = tipo;
		this.setNome(nome);
		this.sedeLegale = sedeLegale;
	}

	public String getPartitaIva() {
		return partitaIva;
	}

	public void setPartitaIva(String partitaIva) {
		this.partitaIva = partitaIva;
	}

	public int getNumDipendenti() {
		return numDipendenti;
	}

	public void setNumDipendenti(int numDipendenti) {
		this.numDipendenti = numDipendenti;
	}

	public String getMission() {
		return mission;
	}

	public void setMission(String mission) {
		this.mission = mission;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getSedeLegale() {
		return sedeLegale;
	}

	public void setSedeLegale(String sedeLegale) {
		this.sedeLegale = sedeLegale;
	}


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	@Override
	public String toString() {
		return "AziendaFruitrice [partitaIva=" + partitaIva + ", numDipendenti=" + numDipendenti + ", mission="
				+ mission + ", tipo=" + tipo + ", nome=" + nome + ", sedeLegale=" + sedeLegale + "]";
	}
	
	
}
