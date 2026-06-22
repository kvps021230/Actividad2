En esta práctica desarrollé una aplicación web en Java utilizando Servlets y una base de datos MySQL. Primero creé la base de datos llamada empresa y una tabla llamada empleados, donde se almacenan el identificador, el nombre y el departamento de cada empleado.

Posteriormente, creé la clase Database, cuya función es centralizar la conexión con la base de datos. Esta clase contiene la configuración necesaria para conectarse a MySQL mediante JDBC y proporciona un método que devuelve una conexión disponible para ser utilizada por otras clases del proyecto.

También desarrollé el EmployeeServlet, que es el encargado de procesar las solicitudes realizadas por el navegador. En el método doGet(), el Servlet establece una conexión con la base de datos utilizando la clase Database, ejecuta una consulta SQL de tipo SELECT sobre la tabla empleados y obtiene los registros mediante un objeto ResultSet.

Finalmente, el Servlet recorre los resultados obtenidos y genera una página HTML dinámica mostrando el nombre y el departamento de cada empleado registrado en la base de datos. De esta manera se logra integrar Java, Servlets, JDBC y MySQL para consultar información almacenada y presentarla al usuario a través de una aplicación web.
