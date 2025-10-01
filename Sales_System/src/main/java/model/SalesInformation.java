package model;

/**
 * 会員情報クラス
 */
public class SalesInformation {

	private String order_date_start; // 注文日付（from）
	private String order_date_end; // 注文日付（to）
	private String member_id; // 会員コード
	private String payment_method; // 支払方法	
	private String regist_flag; // 未納or納品済or全て
	private String item_cd; // 商品コード

	/**
	 * コンストラクタ
	 * @param username
	 * @param usermail
	 * @param usertel
	 * @param useraddress
	 * @param userbirthday
	 * @param userjob
	 * @param userpassword
	 */
	public SalesInformation(String order_date_start, String order_date_end,
			String member_id, String payment_method,
			String regist_flag, String item_cd) {
		this.order_date_start = order_date_start;
		this.order_date_end = order_date_end;
		this.member_id = member_id;
		this.payment_method = payment_method;
		this.regist_flag = regist_flag;
		this.item_cd = item_cd;
	}

	private String order_no; //注文番号
	private String order_date; //注文日
	private String user_name; //会員名
	private String total_amount; //税込合計金額
	private String regist_datetime; //納品日
	private String remarks; //備考
	private int row_no;
	private String item_name;
	private String unit_price;
	private String quantity;
	private String subtotal;

	public SalesInformation(String order_no, String order_date,String member_id, 
			String user_name,String payment_method, String total_amount, 
			String regist_datetime, String remarks, int row_no, String item_cd,
			String item_name, String unit_price ,String quantity, String subtotal) {
		this.order_no = order_no;
		this.order_date = order_date;
		this.member_id = member_id;
		this.user_name = user_name;
		this.payment_method = payment_method;
		this.total_amount = total_amount;
		this.regist_datetime = regist_datetime;
		this.remarks = remarks;
		this.row_no = row_no;
		this.item_cd = item_cd;
		this.item_name = item_name;
		this.unit_price = unit_price;
		this.quantity = quantity;
		this.subtotal = subtotal;

	}

	/**
	 * 注文日付（from）を返します
	 * @return userid
	 */
	public String getOrder_Date_Start() {
		return order_date_start;
	}

	/**
	 * 注文日付（from）をセットします
	 * @param userid
	 */
	public void setOrder_Date_Start(String order_date_start) {
		this.order_date_start = order_date_start;
	}

	/**
	 * 注文日付（to）を返します
	 * @return username
	 */
	public String getOrder_Date_End() {
		return order_date_end;
	}

	/**
	 * 注文日付（to）をセットします
	 * @param username
	 */
	public void setOrder_Date_End(String order_date_end) {
		this.order_date_end = order_date_end;
	}

	/**
	 * 会員コードを返します
	 * @return usermail
	 */
	public String getMember_Id() {
		return member_id;
	}

	/**
	 * 会員コードをセットします
	 * @param usermail
	 */
	public void setMember_Id(String member_id) {
		this.member_id = member_id;
	}

	/**
	 * 支払方法を返します
	 * @return usertel
	 */
	public String getPayment_Method() {
		return payment_method;
	}

	/**
	 * 支払方法をセットします
	 * @param staffName セットする staffName
	 */
	public void setPayment_Method(String payment_method) {
		this.payment_method = payment_method;
	}

	/**
	 * 生年月日を返します
	 * @return userbirthday
	 */
	public String getRegist_Flag() {
		return regist_flag;
	}

	/**
	 * 住所をセットします
	 * @param useraddress
	 */
	public void setRegist_Flag(String regist_flag) {
		this.regist_flag = regist_flag;
	}

	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getItem_Cd() {
		return item_cd;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setItem_Cd(String item_cd) {
		this.item_cd = item_cd;
	}

	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getOrder_No() {
		return order_no;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setOrder_No(String order_no) {
		this.order_no = order_no;
	}

	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getOrder_Date() {
		return order_date;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setOrder_Date(String order_date) {
		this.order_date = order_date;
	}

	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getUser_Name() {
		return user_name;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setUser_Name(String user_name) {
		this.user_name = user_name;
	}

	/**
	 * 税抜合計金額を返します
	 * @return userpassword
	 */
	public String getTotal_Amount() {
		return total_amount;
	}

	/**
	 * 税抜合計金額をセットします
	 * @param userpassword
	 */
	public void setTotal_Amount(String total_amount) {
		this.total_amount = total_amount;
	}

	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getRegist_Datetime() {
		return regist_datetime;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setRegist_Datetime(String regist_datetime) {
		this.regist_datetime = regist_datetime;
	}

	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public int getRow_No() {
		return row_no;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setRow_No(String remarks) {
		this.remarks = remarks;
	}
	
	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getItem_Name() {
		return item_name;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setItem_Name(String item_name) {
		this.item_name = item_name;
	}
	
	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getUnit_Price() {
		return unit_price;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setUnit_Price(String unit_price) {
		this.unit_price = unit_price;
	}
	
	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getQuantity() {
		return quantity;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	
	/**
	 * パスワードを返します
	 * @return userpassword
	 */
	public String getSubtotal() {
		return subtotal;
	}

	/**
	 * パスワードをセットします
	 * @param userpassword
	 */
	public void setSubtotal(String subtotal) {
		this.subtotal = subtotal;
	}
	
}