package com.hozin.loginPractice2;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// login.html에서 보낸 loginid와 loginpw를 꺼낸다.
		String loginid = request.getParameter("loginid");
		String loginpw = request.getParameter("loginpw");
		//loginid="asdf"이고 loginpw="1234"일 때 true.
		if (loginid.equals("asdf") && loginpw.equals("1234")) {
			//꺼낸 loginid와 loginpw를 info.jsp로 보낸다.
			request.getRequestDispatcher("info.jsp").forward(request, response);
		} else {
			//false이면 login.html을 다시 요청한다.
			response.sendRedirect("login.html");
		}
	}

}
