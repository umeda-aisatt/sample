package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.MemberDao;
import exception.SalesSystemException;
import model.SalesInformation;

/**
 * 検索画面のサーブレットクラス
 */
@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
	/**
	 * このサーブレットのdoPostメソッドはログイン用に使用します
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		// 画面に入力された注文情報を取得
		request.setCharacterEncoding("UTF-8");
		String order_date_start = request.getParameter("order_date_start");
		String order_date_end = request.getParameter("order_date_end");
		String member_id = request.getParameter("member_id");
		String payment_method = request.getParameter("payment_method");
		String regist_flag = request.getParameter("regist_flag");
		String item_cd = request.getParameter("item_cd");
		
		//【エラーチェック】入力値をコンソールで確認
		System.out.println("開始日："+order_date_start);  
		System.out.println("終了日："+order_date_end);
		System.out.println("会員ID："+member_id);
		System.out.println("支払方法："+payment_method);
		System.out.println("登録日："+regist_flag);
		System.out.println("商品コード："+item_cd);
		
		//エラーがないかコンソールで確認
		if(payment_method==null) {
			
			System.out.println("入力値の読み取りに失敗");
			
		}else {
			System.out.println("入力値の読み取りまでは問題ないです。");
		}
		
		String nextPage = null;
		
		try {
			// ログイン処理（DBにユーザーIDとユーザー名の組み合わせがある会員がいるかチェック）
			// ログインできない場合は例外（CampusException）を発生させます
			MemberDao memberDao = new MemberDao();
			SalesInformation orderinfo = 
				new	SalesInformation(order_date_start, order_date_end, member_id,
							payment_method, regist_flag, item_cd);
			
			List<SalesInformation> orderList = memberDao.findOrders(orderinfo);
			
			//エラーがないかコンソールで確認
			if(orderList==null) {
				
				System.out.println("入力値のリスト化に失敗");
				
			}else {
				System.out.println("入力値のリスト化までは問題ないです。");
			}
			
			// 取得した会員情報をリクエストスコープにセット
			request.setAttribute("orderList", orderList);
			

			// 検索結果表示画面へ遷移する準備
			nextPage = "Search.jsp";

		} catch (SalesSystemException e) {
			// ログインできなかった場合はメッセージをセットしてlogin.jspに表示
			String message = e.getMessage();
			request.setAttribute("message", message);
			request.setAttribute("error", "true");

			// ログイン画面へ遷移する準備
			nextPage = "Search.jsp";

		}

		// 次の画面に遷移
		RequestDispatcher requestDispatcher = request.getRequestDispatcher(nextPage);
		requestDispatcher.forward(request, response);
	}

}