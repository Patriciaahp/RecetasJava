<%@ page import="com.recetas.dao.RecetaDAO" %>
<%@ page import="java.util.*" %>
<%
    RecetaDAO dao = new RecetaDAO();
    List<String[]> recetas = dao.listarRecetas();
%>
<html>
<head><title>Mostrar Recetas</title></head>
<body>
    <h2>Listado de Recetas</h2>
    <table border="1">
        <tr><th>ID</th><th>Nombre</th><th>Dificultad</th></tr>
        <% for(String[] r : recetas){ %>
            <tr>
                <td><%=r[0]%></td>
                <td><%=r[1]%></td>
                <td><%=r[2]%></td>
            </tr>
        <% } %>
    </table>
    <a href="insertar.jsp">Insertar nueva receta</a>
</body>
</html>
