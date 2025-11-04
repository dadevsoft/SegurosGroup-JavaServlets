package dominio;

public class Contrataciones {

	private int idContrataciones;
	private String nombreUsuario;
	private int idSeguro;
	private double costoContratacione;
	
	public Contrataciones(int idContrataciones, String nombreUsuario, int idSeguro, double costoContratacione) {
		this.idContrataciones = idContrataciones;
		this.nombreUsuario = nombreUsuario;
		this.idSeguro = idSeguro;
		this.costoContratacione = costoContratacione;
	}

	public int getIdContrataciones() {
		return idContrataciones;
	}

	public void setIdContrataciones(int idContrataciones) {
		this.idContrataciones = idContrataciones;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public int getIdSeguro() {
		return idSeguro;
	}

	public void setIdSeguro(int idSeguro) {
		this.idSeguro = idSeguro;
	}

	public double getCostoContratacione() {
		return costoContratacione;
	}

	public void setCostoContratacione(int costoContratacione) {
		this.costoContratacione = costoContratacione;
	}
	
	
	
}
