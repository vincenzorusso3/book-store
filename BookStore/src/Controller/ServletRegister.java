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

		boolean valid = InputValidator.isSafeName(fullName) && fullName.length() <= 20
				&& InputValidator.isSafeName(cognome)
				&& InputValidator.isSafeEmail(email)
				&& InputValidator.isSafeUsername(userName)
				&& InputValidator.isSafePassword(password) && password.length() >= 6
				&& password.equals(request.getParameter("conpassword"))
				&& InputValidator.isSafeCard(card)
				&& InputValidator.isSafeText(address, 50)
				&& InputValidator.isSafeText(prov, 45)
				&& (com == null || com.isEmpty() || InputValidator.isSafeText(com, 45));
		if (!valid) {
			request.setAttribute("errMessage", "Input non valido: controlla i campi e usa solo caratteri consentiti.");
			request.getRequestDispatcher("newregister.jsp").forward(request, response);
			return;
		}

		UserBean UserBean = new UserBean(userName, password);
		UserBean.setNome(fullName.trim());
		UserBean.setCognome(cognome.trim());
		UserBean.setEmail(email.trim());
		UserBean.setAddress(address.trim());
		UserBean.setCard(InputValidator.normalizeCard(card));
		UserBean.setProvincia(prov.trim());
		UserBean.setComune(com == null ? null : com.trim());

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
