<%@page import="java.util.List"%>
<%@page import="dominio.Seguros"%>
<%@page import="dominio.TipoSeguro"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<style>
    table {
        border-collapse: collapse; 
    }

    th, td {
        border: 1px solid #000;
        padding: 8px
        text-align: left;
    }

    th {
        background-color: #f2f2f2; 
    }
</style>
<title>Listado de Seguros</title>
</head>
<body>

	<nav>
		<a href="Inicio.jsp">Inicio</a> | <a href="AgregarSeguro.jsp">Agregar
			seguro</a> | <a href="servletAgregarSeguro">Listar seguros</a>
	</nav>

	<h3>Tipos de seguros disponibles</h3>

	<form method="get" action="servletListarSeguros">
		<label for="tipoSeguro">Filtrar por tipo de seguro:</label> <select
			name="tipoSeguro">
			<option value="">Todos</option>
			<%
			List<TipoSeguro> listaTipos = (List<TipoSeguro>) request.getAttribute("listaTipos");
			if (listaTipos != null) {
				for (TipoSeguro t : listaTipos) {
			%>
			<option value="<%=t.getIdTipo()%>"><%=t.getDescripcion()%></option>
			<%
			}
			}
			%>
		</select> <input type="submit" value="Filtrar">
	</form>

	<table>
		<thead>
			<tr>
				<th>ID Seguro</th>
				<th>Descripción</th>
				<th>Tipo</th>
				<th>Costo Contratación</th>
				<th>Costo Máximo Asegurado</th>
			</tr>
		</thead>
		<tbody>
			<%
			List<Seguros> listaSeguros = (List<Seguros>) request.getAttribute("listaSeguros");
			if (listaSeguros != null && !listaSeguros.isEmpty()) {
				for (Seguros s : listaSeguros) {
			%>
			<tr>
				<td><%=s.getIdSeguro()%></td>
				<td><%=s.getDescripcion()%></td>
				<td>
					<%
					String tipoNombre = "";
					if (listaTipos != null) {
						for (TipoSeguro t : listaTipos) {
							if (t.getIdTipo() == s.getIdTipo()) {
						tipoNombre = t.getDescripcion();
						break;
							}
						}
					}
					out.print(tipoNombre);
					%>
				</td>
				<td>$<%=s.getCostoContratacion()%></td>
				<td>$<%=s.getCostoAsegurado()%></td>
			</tr>
			<%
			}
			} else {
			}
			%>
		</tbody>
	</table>

</body>
</html>

