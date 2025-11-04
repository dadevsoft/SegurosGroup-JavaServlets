package dao;

import java.util.List;
import dominio.Seguros;

public interface SeguroDao {
    public boolean agregarSeguro(Seguros s);
    public List<Seguros> listarSeguros();
    public List<Seguros> listarPorTipo(int idTipo);
    public int obtenerId();
}