package com.main;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * ServletOpinion: Recibe el nombre y apellido desde un formulario y
 * los muestra en una página de respuesta.
 * Mapeado a la URL "/opinion".
 */
@WebServlet(name = "ServletOpinion", urlPatterns = {"/opinion"})
public class ServletOpinion extends HttpServlet {

    /**
     * Procesa peticiones para métodos HTTP GET y POST.
     * En este caso, procesamos la petición GET enviada desde el formulario.
     *
     * @param request objeto de solicitud del servlet
     * @param response objeto de respuesta del servlet
     * @throws ServletException si ocurre un error específico de servlet
     * @throws IOException si ocurre un error de E/S
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Configurar la respuesta
        response.setContentType("text/html;charset=UTF-8");

        // 2. Obtener los parámetros del formulario
        // Nota: Los nombres de los parámetros deben coincidir con los 'name' en index.html
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");

        // 3. Escribir la respuesta HTML
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Respuesta del Servlet</title>");  
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background-color: #f0f8ff; text-align: center; padding-top: 50px; }");
            out.println(".card { background-color: white; padding: 40px; border-radius: 12px; box-shadow: 0 6px 15px rgba(0, 0, 0, 0.15); display: inline-block; }");
            out.println("h1 { color: #007bff; }");
            out.println("p { font-size: 1.2em; color: #333; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='card'>");
            
            // Mostrar el saludo personalizado con los datos recibidos
            out.println("<h1>¡Hola, " + nombre + " " + apellido + "!</h1>");
            out.println("<p>Tus datos fueron recibidos exitosamente por el ServletOpinion.</p>");
            out.println("<p>Este es un ejemplo clásico de interacción cliente-servidor en Java Web.</p>");
            
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Maneja el método HTTP <code>GET</code>.
     *
     * @param request objeto de solicitud del servlet
     * @param response objeto de respuesta del servlet
     * @throws ServletException si ocurre un error específico de servlet
     * @throws IOException si ocurre un error de E/S
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Maneja el método HTTP <code>POST</code>.
     *
     * @param request objeto de solicitud del servlet
     * @param response objeto de respuesta del servlet
     * @throws ServletException si ocurre un error específico de servlet
     * @throws IOException si ocurre un error de E/S
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Proporciona una breve descripción del servlet.
     *
     * @return String que contiene la descripción del servlet
     */
    @Override
    public String getServletInfo() {
        return "Servlet que recibe nombre y apellido y saluda.";
    }// </editor-fold>
}