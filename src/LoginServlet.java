import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get username and password from the request
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Set response content type
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            // Create HTML response
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Login Result</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 20px; }");
            out.println(".message-container { max-width: 500px; margin: 100px auto; background-color: white; ");
            out.println("padding: 30px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1); text-align: center; }");
            out.println("h2 { color: #333; }");
            out.println(".weak { color: #ff6b6b; }");
            out.println(".welcome { color: #51cf66; }");
            out.println("a { display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: #007bff; ");
            out.println("color: white; text-decoration: none; border-radius: 4px; }");
            out.println("a:hover { background-color: #0056b3; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='message-container'>");
            
            // Check password length
            if (password != null && password.length() < 8) {
                out.println("<h2 class='weak'>Hello " + username + ", your password is weak. Try a strong one.</h2>");
            } else {
                out.println("<h2 class='welcome'>Welcome " + username + "</h2>");
            }
            
            out.println("<a href='Login.html'>Back to Login</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        } finally {
            out.close();
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect GET requests to the login page
        response.sendRedirect("Login.html");
    }
}
