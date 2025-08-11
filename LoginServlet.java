import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.RequestDispatcher;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	
	

	public LoginServlet() {
        super();
        
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String password = request.getParameter("password");

        if(name.equals("admin") && password.equals("wipro")) {
            // Forward to SuccessServlet
            RequestDispatcher rd = request.getRequestDispatcher("SuccessServlet");
            rd.forward(request, response);
        } else {
            // Forward to Fail.html
            RequestDispatcher rd = request.getRequestDispatcher("Fail.html");
            rd.forward(request, response);
        }
    }
}

