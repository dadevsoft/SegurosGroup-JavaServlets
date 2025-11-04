<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="dominio.Seguros" %>
<%@ page import="dominio.SeguroDaoImplements" %>
<%@ page import="java.util.List" %>
<%@ page import="dominio.TipoSeguro" %>
<%@ page import="dominio.TipoSeguroDaoImplements" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>

input[name="TxtCostoMax"],
  select{
    width: 194px;
}
input[name="TxtDescripcion"],
  select{
    width: 194px;
    margin-left: 85px;
}

input[name="TxtContratacion"],
  select{
    width: 194px;
    margin-left: 42px;
}
input[name="tipoSeguro"],
  select{
    width: 201px;
    margin-left: 67px;

}



</style>
</head>
<body>
<a href="Inicio.jsp">Inicio</a>
<a href="AgregarSeguro.jsp">Agregar seguro</a>
<a href="ListarSeguros.jsp">Listar seguros</a>
<br>
<h1>Agregar seguros</h1> 

<% 
Seguros s = new Seguros();
SeguroDaoImplements sDao = new SeguroDaoImplements();
int id=0;
String btn = request.getParameter("BtnAceptar");
if (btn == null) {
    id=sDao.obtenerId();
} else {
    id=sDao.obtenerId()+1;
}
		
 TipoSeguroDaoImplements dao = new TipoSeguroDaoImplements();
 List<TipoSeguro> lista = dao.listarSeguros();
%>


<form action="servletAgregarSeguro" method="post">
Id Seguros <%=id%><br>
Descripcion <input type="text" name="TxtDescripcion" /><br>
Tipo de seguro <select name="tipoSeguro">
<%
    for (TipoSeguro tipo : lista) {
%>
        <option value="<%=tipo.getIdTipo()%>"><%=tipo.getDescripcion()%></option>
<%
    }
%>
</select><br>
Costo contratación <input type="text" name="TxtContratacion" /><br>
Costo máximo asegurado <input type="text" name="TxtCostoMax" /><br>
<input type="submit" name="BtnAceptar" value="Aceptar" /><br>





</form>

</body>
</html>