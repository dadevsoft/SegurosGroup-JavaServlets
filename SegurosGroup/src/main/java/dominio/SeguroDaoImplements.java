package dominio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dao.SeguroDao;

public class SeguroDaoImplements implements SeguroDao {

    private String host = "jdbc:mysql://localhost:3306/";
    private String user = "root";
    private String pass = "root";
    private String dbName = "segurosgroup?useUnicode=yes&characterEncoding=UTF-8&useSSL=false";

    @Override
    public boolean agregarSeguro(Seguros s) {
        Connection cn = null;
        boolean exito = false;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(host + dbName, user, pass);

            String query = "INSERT INTO seguros (descripcion, idTipo, costoContratacion, costoAsegurado) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = cn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            pst.setString(1, s.getDescripcion());
            pst.setInt(2, s.getIdTipo());
            pst.setDouble(3, s.getCostoContratacion());
            pst.setDouble(4, s.getCostoAsegurado());

            int filas = pst.executeUpdate();
            if (filas > 0) {
                ResultSet rs = pst.getGeneratedKeys();
                if (rs.next()) {
                    int nuevoId = rs.getInt(1);
                    s.setIdSeguro(nuevoId);
                    //System.out.println("✅ Seguro agregado con ID: " + nuevoId);
                }
                exito = true;
            }

            pst.close();
            cn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return exito;
    }

    @Override
    public int obtenerId() {
    	int UltimoId=-1;
    	Connection cn = null;
    	
    	try {
        	Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
        	e.printStackTrace();
        } 
    	try
    	{
    		cn = DriverManager.getConnection(host+dbName, user,pass);
            Statement st = cn.createStatement();
    		ResultSet rs = st.executeQuery("SELECT MAX(idSeguro) AS maxId FROM segurosgroup.seguros");
            if (rs.next()) {
                UltimoId = rs.getInt("maxId");
            }
    	}
    	catch (Exception e) {
    		e.printStackTrace();
    	}
    	if(UltimoId==-1) {
    		return 1;
    	}else
		return UltimoId+1;
    }

    @Override
    public List<Seguros> listarSeguros() {
        List<Seguros> lista = new ArrayList<>();
        Connection cn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(host + dbName, user, pass);

            String query = "SELECT * FROM seguros";
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Seguros s = new Seguros();
                s.setIdSeguro(rs.getInt("idSeguro"));
                s.setDescripcion(rs.getString("descripcion"));
                s.setIdTipo(rs.getInt("idTipo"));
                s.setCostoContratacion(rs.getDouble("costoContratacion"));
                s.setCostoAsegurado(rs.getDouble("costoAsegurado"));
                lista.add(s);
            }

            rs.close();
            st.close();
            cn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public List<Seguros> listarPorTipo(int idTipo) {
        List<Seguros> lista = new ArrayList<>();
        Connection cn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(host + dbName, user, pass);

            String query = "SELECT * FROM seguros WHERE idTipo = ?";
            PreparedStatement pst = cn.prepareStatement(query);
            pst.setInt(1, idTipo);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Seguros s = new Seguros();
                s.setIdSeguro(rs.getInt("idSeguro"));
                s.setDescripcion(rs.getString("descripcion"));
                s.setIdTipo(rs.getInt("idTipo"));
                s.setCostoContratacion(rs.getDouble("costoContratacion"));
                s.setCostoAsegurado(rs.getDouble("costoAsegurado"));
                lista.add(s);
            }

            rs.close();
            pst.close();
            cn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
