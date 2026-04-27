package ht.mbds.sergebeauboeuf.tp0sergebeauboeuf;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        // Hello
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        //out.println("<h1>" + message + "</h1>");
        out.println("<h1>Bravo ! C'est ma première modification de Servlet.</h1>");
        out.println("<p>Date et heure du serveur : " + new java.util.Date() + "</p>");
        out.println("</body></html>");
    }

    public void destroy() {
    }
}