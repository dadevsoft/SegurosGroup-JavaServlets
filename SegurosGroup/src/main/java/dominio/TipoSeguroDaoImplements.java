package dominio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.TipoSeguroDao;

public class TipoSeguroDaoImplements implements TipoSeguroDao {
    private String host = "jdbc:mysql://localhost:3306/";
    private String user = "root";
    private String pass = "root";
    private String dbName = "segurosgroup?useUnicode=yes&characterEncoding=UTF-8&useSSL=false";

    @Override
    public List<TipoSeguro> listarSeguros() {
        List<TipoSeguro> lista = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(host + dbName, user, pass);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT idTipo, descripcion FROM tipoSeguros");

            while (rs.next()) {
                TipoSeguro tipo = new TipoSeguro();
                tipo.setIdTipo(rs.getInt("idTipo"));
                tipo.setDescripcion(rs.getString("descripcion"));
                lista.add(tipo);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}


