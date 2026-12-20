package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.http.Part;

import dao.UploadedCsvFileDao;


public class CsvFileReadLogic {
	/**
	 * Fileクラスのオブジェクトを生成
	 * @param filePath
	 * @throws IOException 
	 * @throws SQLException 
	 * @throws ClassNotFoundException 
	 * @throws IllegalAccessException 
	 * @throws InstantiationException 
	 */
	public void executeReadFile(Part part, String absolutePath) throws IOException, InstantiationException, IllegalAccessException, ClassNotFoundException, SQLException {
		// 指定されたパスにファイルを保存
		part.write(absolutePath);

		// ファイルオブジェクトの生成
		File file = new File(absolutePath);

		// ファイルを読み込んでINSERTするテキストを抽出
		getFileString(file);
	}
	/**
	 * @throws FileNotFoundException 
	 * 
	 */
	protected void getFileString(File file) {

		String fileName = ".";
		
		File file1 = new File(fileName);
		if (!file1.exists()) {
			System.out.println("ファイルが存在しません");
			return;
		}
		try(FileReader fileReader = new FileReader(fileName) ;
			BufferedReader bufferedReader = new BufferedReader(fileReader) ){
			
			// データを格納するクラスのインスタンスを生成
			Csvinfor csvinfor = new Csvinfor();

			String line = null;
				while ((line = bufferedReader.readLine()) != null) { 
					String[] arrayStr = line.split(",");
					
					csvinfor.setCsv_Date(arrayStr[0]);
					csvinfor.setCsv_Time(arrayStr[1]);
					csvinfor.setCsv_Personnel(arrayStr[3]);
					csvinfor.setCsv_Location(arrayStr[4]);
					csvinfor.setCsv_Qrinfor(arrayStr[5]);
					csvinfor.setCsv_Quantity(arrayStr[6]);
					
					// INSERT実行処理の呼び出し
					// UploadedTextFileDaoをインスタンス化
					UploadedCsvFileDao csvFileDao = new UploadedCsvFileDao();
					// DB関連の処理実行
					csvFileDao.executeInsert(csvinfor);

				}
			} catch (IOException e) {
				System.out.println(e);
			}
	}
}

