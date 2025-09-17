<%@ page import="com.recetas.dao.RecetaDAO" %>
<%@ page import="java.util.*" %>
<%
    RecetaDAO dao = new RecetaDAO();
    if("POST".equalsIgnoreCase(request.getMethod())){
        String nombre = request.getParameter("nombre");
        String dif = request.getParameter("dificultad");
        if(nombre != null && dif != null){
            dao.insertarReceta(nombre, Integer.parseInt(dif));
        }
    }
    List<String[]> dificultades = dao.listarDificultades();
%>
<html>
<head><title>Insertar Receta</title></head>
<body>
    <h2>Insertar nueva receta</h2>
    <form method="post">
        Nombre: <input type="text" name="nombre" required>
        Dificultad:
        <select name="dificultad">
            <% for(String[] d : dificultades){ %>
                <option value="<%=d[0]%>"><%=d[1]%></option>
            <% } %>
        </select>
        <input type="submit" value="Guardar">
    </form>
    <a href="mostrar.jsp">Ver recetas</a>
</body>
</html>
