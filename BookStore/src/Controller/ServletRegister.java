package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.InputValidator;
import Model.UserBean;
import Model.UserBeanDAO;

/**
 * Servlet implementation class ServletRegister
 */
@WebServlet("/ServletRegister")
public class ServletRegister extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ServletRegister() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Copying all the input parameters in to local variables
		String fullName = request.getParameter("nome");
		String email = request.getParameter("email");
		String userName = request.getParameter("username");
		String password = request.getParameter("password");
		String address = request.getParameter("address");
		String card = request.getParameter("card");
		String cognome = request.getParameter("cognome");
		String prov=request.getParameter("provinces");
		String com=request.getParameter("comuni");

		UserBean UserBean = new UserBean();
		// Using Java Beans - An easiest way to play with group of related data
		UserBean.setUsr(userName);
		UserBean.setPsw(password);
		UserBean.setAddress(address);
		UserBean.setCard(card);
		UserBean.setNome(fullName);
		UserBean.setCognome(cognome);
		UserBean.setEmail(email);
		UserBean.setProvincia(prov);
		UserBean.setComune(com);


		boolean valid = InputValidator.isSafeName(fullName)
				&& InputValidator.isSafeName(cognome)
				&& InputValidator.isSafeEmail(email)
				&& InputValidator.isSafeUsername(userName)
				&& InputValidator.isSafePassword(password)
				&& InputValidator.isSafeCard(card)
				&& address != null && address.length() <= 200
				&& prov != null && prov.length() <= 80
				&& com != null && com.length() <= 80;
		if (!valid) {
			request.setAttribute("errMessage", "Input non valido: controlla i campi e usa solo caratteri consentiti.");
			request.getRequestDispatcher("newregister.jsp").forward(request, response);
			return;
		}
		UserBean.setNome(InputValidator.sanitizeText(fullName, 80));
		UserBean.setCognome(InputValidator.sanitizeText(cognome, 80));
		UserBean.setEmail(InputValidator.sanitizeText(email, 254));
		UserBean.setAddress(InputValidator.sanitizeText(address, 200));
		UserBean.setCard(InputValidator.sanitizeText(card, 19));
		UserBean.setProvincia(InputValidator.sanitizeText(prov, 80));
		UserBean.setComune(InputValidator.sanitizeText(com, 80));

		UserBeanDAO userBeanDAO = new UserBeanDAO();

		// The core Logic of the Registration application is present here. We
		// are going to insert user data in to the database.
		int userRegistered = userBeanDAO.doSave(UserBean);

		if (userRegistered >= 1) // On success, you can display a message to
			// user on Home page
		{
			request.getRequestDispatcher("newlogin.jsp").forward(request, response);
		} else // On Failure, display a meaningful message to the User.
		{
			request.setAttribute("errMessage", userRegistered);
			request.getRequestDispatcher("newregister.jsp").forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
