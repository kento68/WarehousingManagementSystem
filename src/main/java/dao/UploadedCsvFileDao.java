package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Csvinfor;

public class UploadedCsvFileDao {
	 // データベース接続に使用する情報
	  private final String JDBC_URL =  "jdbc:MySQL://localhost/inventory?useSSL=false";
	  private final String DB_USER = "root";
	  private final String DB_PASS = System.getenv("DB_PASS");
	  
		/**
		 * DB関連の処理を実行するメソッド
		 * @param contentStr 
		 * @throws SQLException 
		 * @throws ClassNotFoundException 
		 * @throws IllegalAccessException 
		 * @throws InstantiationException 
		 */	
	  
	  public void executeInsert(Csvinfor csvinfor) {
		 // JDBCドライバをロード
	 	try {
	 		Class.forName("com.mysql.cj.jdbc.Driver");
	 	} catch (ClassNotFoundException e1) {
	 		e1.printStackTrace();
	 	}

	    // データベース接続
	    try(Connection conn = DriverManager.getConnection(
	          JDBC_URL, DB_USER, DB_PASS)) {

	      // INSERT文の準備(idは自動連番なので指定しなくてよい）
	      String sql = "INSERT INTO WAREHOUSING(ID, DBDATE, DBTIME, PERSONNAL, LOCATION, QRINFOR, QUANTITY) VALUES(?, ?, ?, ?, ?, ?, ?)";
	      PreparedStatement pStmt = conn.prepareStatement(sql);
	
	      // INSERT文中の「?」に使用する値を設定しSQLを完成
	      pStmt.setString(1, csvinfor.getCsv_Id());
	      pStmt.setString(2, csvinfor.getCsv_Date());
	      pStmt.setString(3, csvinfor.getCsv_Time());
	      pStmt.setString(4, csvinfor.getCsv_Personnel());
	      pStmt.setString(5, csvinfor.getCsv_Location());
	      pStmt.setString(6, csvinfor.getCsv_Qrinfor());
	      pStmt.setString(7, csvinfor.getCsv_Quantity());

	      // INSERT文を実行
	      int result = pStmt.executeUpdate();

	      if (result != 1) {
	        return;
	      }
	    } catch (SQLException e) {
	      e.printStackTrace();
	      return;
	    }
	    return;
	  }
}
