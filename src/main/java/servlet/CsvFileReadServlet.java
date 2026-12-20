package servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import model.CsvFileReadLogic;

/**
 * Servlet implementation class CsvFileReadServlet
 */
@WebServlet("/CsvFileReadServlet")
@MultipartConfig(
	    maxFileSize=10000000,
	    maxRequestSize=10000000,
	    fileSizeThreshold=10000000
	)
public class CsvFileReadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// ファイル選択画面をフォワード
		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/csvFileUpload.jsp");
		dispatcher.forward(request, response);
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 文字コード指定
		response.setContentType("text/html; charset=UTF-8");
		Part part = null;
		try {
			// Partオブジェクトの取得
			part = request.getPart("upload_file");
			System.out.println(part);

			
			// ファイルが選択されていない時のエラーをキャッチ
			} catch (IOException e) {
				printFileSelectErrorScreen(request, response);
				return;
				}
		
		// アップロードされたファイル名の取得
				String fileName = getFileName(part);
				System.out.println(fileName);
				// 仮保存先のパスを指定
				String filePath = "/uploaded";
				System.out.println(filePath);
				// 絶対パスの定義
				String absolutePath = getServletContext().getRealPath(filePath + "/" + fileName);
				System.out.println(absolutePath);

				try {
					// ファイルを読み込みDBに保存するアプリの実行
					execute(part, absolutePath);
					// アプリの実行に関するエラーのキャッチ
				} catch (Exception e) {
					e.printStackTrace();
					return;
				}

				// 成功画面をフォワード
				RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/success.jsp");
				dispatcher.forward(request, response);
			}
	
	/**
	 * 警告画面をフォワード
	 * @throws IOException 
	 * @throws ServletException 
	 */
	private void printFileSelectErrorScreen(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 警告画面をフォワード
		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/notCorrectFile.jsp");
		dispatcher.forward(request, response);
	}
	private void execute(Part part, String absolutePath) throws InstantiationException, IllegalAccessException, ClassNotFoundException, IOException, SQLException {
		
		// CsvFileReadLogicをインスタンス化
		CsvFileReadLogic csvFile = new CsvFileReadLogic();
						
		// ファイル関連の処理を実行
		csvFile.executeReadFile(part, absolutePath);
		
	}
	private String getFileName(Part part) {
		// TODO 自動生成されたメソッド・スタブ
		return null;
	}

}
