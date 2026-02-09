import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class RedirectServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get the search query from the form
        String query = request.getParameter("query");
        
        // Encode the query for URL
        String encodedQuery = java.net.URLEncoder.encode(query, "UTF-8");
        
        // Redirect to Google with the search query
        String googleRedirectUrl = "https://www.google.com/search?q=" + encodedQuery;
        response.sendRedirect(googleRedirectUrl);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect GET requests to the redirect page
        response.sendRedirect("Redirect.html");
    }
}
