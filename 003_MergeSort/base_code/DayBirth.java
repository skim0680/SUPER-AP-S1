import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;


class DayBirth {
	private int year, month, day, births;
	private String gender;
	
	public DayBirth(int year, int month, int day, String gender, int births){
		this.year = year;
		this.month = month;
		this.day = day;
		this.gender = gender;
		this.births = births;
	}
	
	public int getYear(){
		return year;
	}
	public int getMonth(){
		return month;
	}
	public int getDay(){
		return day;
	}
	public String getGender(){
		return gender;
	}
	public int getBirths(){
		return births;
	}
}