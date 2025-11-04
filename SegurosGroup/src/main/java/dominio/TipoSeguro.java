package dominio;

public class TipoSeguro {
	private int idTipo;
    private String descripcion;

    private static int idAnt=0;
    
    public TipoSeguro() {
		
	}
    public TipoSeguro(String descripcion) {
        this.idTipo = idAnt++;
        this.descripcion = descripcion;
    }

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
