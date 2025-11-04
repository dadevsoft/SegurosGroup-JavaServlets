package servlets;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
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


@WebServlet("/servletAgregarSeguro")
public class servletAgregarSeguro extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public servletAgregarSeguro() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	if (request.getParameter("tipoSeguro") != null) {
    		SeguroDaoImplements sdao = new SeguroDaoImplements();
    		TipoSeguroDaoImplements tsdao = new TipoSeguroDaoImplements();

    		ArrayList<Seguros> listaSeguros = new ArrayList<>();
    		ArrayList<TipoSeguro> listaTipos = (ArrayList<TipoSeguro>) tsdao.listarSeguros();

    		String idTipo = request.getParameter("tipoSeguro");

    		if (idTipo != null && !idTipo.isEmpty()) {
    			int id = Integer.parseInt(idTipo);
    			listaSeguros = (ArrayList<Seguros>) sdao.listarPorTipo(id);
    		} else {
    			listaSeguros = (ArrayList<Seguros>) sdao.listarSeguros();
    		}

    		request.setAttribute("listaSeguros", listaSeguros);
    		request.setAttribute("listaTipos", listaTipos);

    		RequestDispatcher rd = request.getRequestDispatcher("/ListarSeguros.jsp");
    		rd.forward(request, response);
    	}
    }
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		SeguroDaoImplements sDao = new SeguroDaoImplements();
	    Seguros s = new Seguros();

	    s.setIdSeguro(sDao.obtenerId());
	    s.setDescripcion(request.getParameter("TxtDescripcion"));
	    s.setIdTipo(Integer.parseInt(request.getParameter("tipoSeguro")));
	    s.setCostoContratacion(Double.parseDouble(request.getParameter("TxtContratacion")));
	    s.setCostoAsegurado(Double.parseDouble(request.getParameter("TxtCostoMax")));

	    sDao.agregarSeguro(s);

	    response.sendRedirect("AgregarSeguro.jsp"); // 
	}

}
