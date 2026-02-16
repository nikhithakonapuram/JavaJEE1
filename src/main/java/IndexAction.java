

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/IndexAction")
public class IndexAction extends GenericServlet {
	
		public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
			String userid=request.getParameter("uid");
			String password=request.getParameter("pa");
			
			PrintWriter out=response.getWriter();
			
			if(userid.equals(password)) {
				out.println("Login Successful");
			}else {
				out.println("User Id/Password not matched");
			}
			
	}

}
