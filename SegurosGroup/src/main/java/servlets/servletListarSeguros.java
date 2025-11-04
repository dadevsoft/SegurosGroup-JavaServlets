package servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dominio.SeguroDaoImplements;
import dominio.Seguros;
import dominio.TipoSeguro;
import dominio.TipoSeguroDaoImplements;

@WebServlet("/servletListarSeguros")
public class servletListarSeguros extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public servletListarSeguros() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        SeguroDaoImplements sDao = new SeguroDaoImplements();
        TipoSeguroDaoImplements tsDao = new TipoSeguroDaoImplements();


        List<TipoSeguro> listaTipos = tsDao.listarSeguros();
        request.setAttribute("listaTipos", listaTipos);


        String idTipo = request.getParameter("tipoSeguro");
        List<Seguros> listaSeguros;

        if (idTipo != null && !idTipo.isEmpty()) {
            int id = Integer.parseInt(idTipo);
            listaSeguros = sDao.listarPorTipo(id);
        } else {
            listaSeguros = sDao.listarSeguros();
        }

        request.setAttribute("listaSeguros", listaSeguros);

        RequestDispatcher rd = request.getRequestDispatcher("/ListarSeguros.jsp");
        rd.forward(request, response);
    }
}
