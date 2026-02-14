
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.conversion.ConversionConcrete;

@WebServlet(urlPatterns = {"/ConvertServelet.do"})
public class ConvertServelet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        double amount;
        System.out.println(req.getParameter("amount"));
        amount = Integer.parseInt(req.getParameter("amount"));
        
        String toCurrency = req.getParameter("toCurrency");
        
        ConversionConcrete cc = new ConversionConcrete(amount, toCurrency);
        
        String[] results = cc.getDetails();
        
        req.setAttribute("results", results);
        
        
        RequestDispatcher disp = req.getRequestDispatcher("Converted.jsp");
        disp.forward(req, resp);
    }

    

  
}
