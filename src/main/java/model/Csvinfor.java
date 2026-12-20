package model;

import java.io.Serializable;

public class Csvinfor implements Serializable {
	private String csv_Id;
	private String csv_Date;
	private String csv_Time;
	private String csv_Personnel;
	private String csv_Location;
	private String csv_Qrinfor;
	private String csv_Quantity;
	
	public Csvinfor() {}
	public Csvinfor(String csv_Id,String csv_Date, String csv_Time, String csv_Personnel, String csv_Location, String csv_Qrinfor, String csv_Quantity) {
		this.csv_Id= csv_Id;
		this.csv_Date = csv_Date;
		this.csv_Time = csv_Time;
		this.csv_Personnel = csv_Personnel;
		this.csv_Location = csv_Location;
		this.csv_Qrinfor = csv_Qrinfor;
		this.csv_Quantity = csv_Quantity;
	}
	public String getCsv_Id() {
		return csv_Id;
	}
	public void setCsv_Id(String csv_Id) {
		this.csv_Id = csv_Id;
	}
	public String getCsv_Date() {
		return csv_Date;
	}
	public void setCsv_Date(String csv_Date) {
		this.csv_Date = csv_Date;
	}
	public String getCsv_Time() {
		return csv_Time;
	}
	public void setCsv_Time(String csv_Time) {
		this.csv_Time = csv_Time;
	}
	public String getCsv_Personnel() {
		return csv_Personnel;
	}
	public void setCsv_Personnel(String csv_Personnel) {
		this.csv_Personnel = csv_Personnel;
	}
	public String getCsv_Location() {
		return csv_Location;
	}
	public void setCsv_Location(String csv_Location) {
		this.csv_Location = csv_Location;
	}
	public String getCsv_Qrinfor() {
		return csv_Qrinfor;
	}
	public void setCsv_Qrinfor(String csv_Qrinfor) {
		this.csv_Qrinfor = csv_Qrinfor;
	}
	public String getCsv_Quantity() {
		return csv_Quantity;
	}
	public void setCsv_Quantity(String csv_Quantity) {
		this.csv_Quantity = csv_Quantity;
	}

}