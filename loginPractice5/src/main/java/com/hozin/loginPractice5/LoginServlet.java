package com.hozin.loginPractice5;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
		// login.jsp에서 보낸 loginid, loginpw, checked를 꺼낸다.
		String loginid = request.getParameter("loginid");
		String loginpw = request.getParameter("loginpw");
		String checked = request.getParameter("checked");
		//loginid="asdf"이고 loginpw="1234"일 때 true.
		if (loginid.equals("asdf") && loginpw.equals("1234")) {
			//체크박스 체크했을 때 true
			if("on".equals(checked)) {
				// ch2 10 쿠키 3. 쿠키생성 
				// 체크박스 on
				Cookie cookie = new Cookie("id","asdf"); // 쿠키생성 
				cookie.setMaxAge(60*60*24); // 유효기간 설정 
				response.addCookie(cookie); // 응답에 쿠키 추가 
			} else {
				// ch2 10 쿠키 4. 쿠키삭제 
				// 체크박스 off
				Cookie cookie = new Cookie("id",""); // 변경할 쿠키와 같은 이름 쿠키 생성 
				cookie.setMaxAge(0); // 유효기간 0으로 설정(삭제) 
				response.addCookie(cookie); // 응답에 쿠키 추가 
			}
			// 세션을 찾는다.
			HttpSession session = request.getSession();
			// 세션에 id를 저장한다.
			session.setAttribute("id", "asdf");
			//로그인시 boardList.jsp로 보낸다.
			request.getRequestDispatcher("boardList.jsp").forward(request, response);
		} else {
			//false이면 login.jsp로 보낸다.
			//오류 메시지를 넣는다.
			request.setAttribute("msg", "ID 또는 PW 불일치");
			
			RequestDispatcher reqDis = request.getRequestDispatcher("login.jsp");
			reqDis.forward(request, response);
			
		}
	}

}
