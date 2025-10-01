package dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import exception.SalesSystemException;
import model.SalesInformation;

/**
 * 会員情報関連のDAOクラス
 */
public class MemberDao extends BaseDao {
	/**
	 * コンストラクタ<br>
	 * スーパークラスのコンストラクタ（DB接続）を実施します
	 * @throws MembershipException DB接続に失敗した場合に発生します
	 */
	public MemberDao() throws SalesSystemException {
		super();
	}

	public String getItem_Name(int code) throws SalesSystemException {
		
		String item_name;
		
		try {
			
			String sql = "SELECT item_name FROM m_item WHERE item_cd=?";
			
			// 検索の実行
			ps = con.prepareStatement(sql);
			ps.setInt(1, code);
			rs = ps.executeQuery();
			
			item_name = rs.getString("item_name");
			
		}catch(SQLException e) {
			
			e.printStackTrace();
			throw new SalesSystemException("商品情報の取得に失敗しました");
			
		}
		
		return item_name;
		
	}
	
	
	
	/**
	 * 売上情報テーブルに登録されている売上情報を検索します<br>
	 * 検索結果が0件の場合は空のリストを返却します
	 * @return 会員情報の入ったリスト
	 * @throws MembershipException 検索失敗の際に発生します
	 **/
	public List<SalesInformation> findOrders(SalesInformation salesinfo) throws SalesSystemException {
		// 売上情報のリスト
		ArrayList<SalesInformation> orderList = new ArrayList<>();

		//入力された項目値をカプセル化
		String order_date_start = salesinfo.getOrder_Date_Start();
		String order_date_end = salesinfo.getOrder_Date_End();
		String member_id = salesinfo.getMember_Id();
		String payment_method = salesinfo.getPayment_Method();
		String regist_flag = salesinfo.getRegist_Flag();
		String item_cd = salesinfo.getItem_Cd();

		//SQL文の条件式
		String date_term = null;
		String member_id_term = null;
		String payment_method_term = null;
		String regist_flag_term = null;
		String item_cd_term = null;
		
		//【エラーチェック】入力値をコンソールで確認
		System.out.println("開始日："+order_date_start);  
		System.out.println("終了日："+order_date_end);
		System.out.println("会員ID："+member_id);
		System.out.println("支払方法："+payment_method);
		System.out.println("登録日："+regist_flag);
		System.out.println("商品コード："+item_cd);

		//注文日付
		//orderテーブル
		if (!order_date_start.equals("") && !order_date_end.equals("")) {

			date_term = "order_date BETWEEN " + order_date_start + " AND " + order_date_end;

		} else if (!order_date_start.equals("") && order_date_end.equals("")) {

			date_term = "order_date=" + order_date_start;

		} else if (order_date_start.equals("") && !order_date_end.equals("")) {

			date_term = "order_date=" + order_date_end;

		} else {

			date_term = "(order_date=0 OR NOT order_date=0)";

		}

		//会員ID
		//orderテーブル
		//if (member_id != null) {
		if (!member_id.equals("")) {

			member_id_term = "member_id=" + member_id;
			
			// SQL文（全条件）
			String sql = "SELECT * FROM `order` "
					+ "INNER JOIN order_detail ON `order`.order_no = order_detail.order_no "
					+ "INNER JOIN `member` ON `order`.member_id = `member`.user_id "
					+ "INNER JOIN m_item ON order_detail.item_cd = m_item.item_cd "
					+ "WHERE "
					+ date_term + " AND "
					+ member_id_term;
			
			System.out.println(sql); //SQL文の内容をコンソールで確認

		} else {

			member_id_term = "(member_id=0 OR NOT member_id=0)";

			//決済方法
			//orderテーブル
			if (payment_method!=null && payment_method.equals("0")) {

				payment_method_term = "payment_method=0";

			} else if (payment_method!=null && payment_method.equals("1")) {

				payment_method_term = "payment_method=1";

			} else if (payment_method!=null && payment_method.equals("2")) {

				payment_method_term = "payment_method=2";

			} else {

				payment_method_term = "(payment_method IS NULL OR NOT payment_method IS NOT NULL)";

			}

			//登録or未登録
			//m_itemテーブル
			if (regist_flag.equals("未納品")) {

				regist_flag_term = "regist_date IS NULL";

			} else if (regist_flag.equals("納品済")) {

				regist_flag_term = "regist_date IS NOT NULL";

			} else {

				regist_flag_term = "(regist_date=20000101 OR NOT regist_date=20000101)";

			}

			//商品コード
			//order_detailテーブル
			if (!item_cd.equals("")) {

				item_cd_term = "order_detail.item_cd=" + item_cd;

			} else {

				item_cd_term = "(order_detail.item_cd=0 OR NOT order_detail.item_cd=0)";

			}
		}
		try {
			// SQL文（全条件）
			String sql = "SELECT * FROM `order` "
					+ "INNER JOIN order_detail ON `order`.order_no = order_detail.order_no "
					+ "INNER JOIN `member` ON `order`.member_id = `member`.user_id "
					+ "INNER JOIN m_item ON order_detail.item_cd = m_item.item_cd "
					+ "WHERE "
					+ date_term + " AND "
					+ member_id_term + " AND "
					+ payment_method_term + " AND "
					+ regist_flag_term + " AND "
					+ item_cd_term;
			
			System.out.println(sql); //SQL文の内容をコンソールで確認
			
			// 検索の実行
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();

			// 検索結果から会員情報の各項目を取得してリストに格納
			while (rs.next()) {

				String order_no_value = rs.getString("order_no"); //注文番号 orderテーブル
				String order_date_value = rs.getString("order_date"); //注文日 orderテーブル
				String member_id_value = rs.getString("member_id"); //会員ID orderテーブル	
				String user_name_value = rs.getString("user_name"); //会員名 memberテーブル
				String payment_method_value = rs.getString("payment_method"); //支払方法 orderテーブル
				String total_amount_value = rs.getString("total_amount"); //税込合計金額 orderテーブル
				String regist_datetime_value = rs.getString("regist_datetime"); //納品 m_itemテーブル
				String remarks_value = rs.getString("remarks"); //備考 orderテーブル
				int row_no_value = rs.getInt("row_no");
				String item_cd_value = rs.getString("item_cd");
				String item_name_value = rs.getString("item_name");
				String unit_price_value = rs.getString("unit_price");
				String quantity_value = rs.getString("quantity");
				String subtotal_value = rs.getString("subtotal");

				SalesInformation orderinfo = new SalesInformation(order_no_value, order_date_value, member_id_value,
						user_name_value, payment_method_value, total_amount_value, regist_datetime_value,
						remarks_value, row_no_value, item_cd_value, item_name_value, unit_price_value, quantity_value, subtotal_value);

				orderList.add(orderinfo);

			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new SalesSystemException("注文情報の取得に失敗しました");
		}
		
		return orderList;

	}

}