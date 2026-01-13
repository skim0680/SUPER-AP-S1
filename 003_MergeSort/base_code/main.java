import pkg.*;
import java.util.*;
import java.io.*;

class main {
	static final long createdNano = System.nanoTime();
	
	public static void main(String args[]) throws Exception {
		ArrayList<DayBirth> allBirths = readFile();
		ArrayList<DayBirth> maleBirths = new ArrayList<>();
		ArrayList<DayBirth> femaleBirths = new ArrayList<>();
		
		for(DayBirth birth: allBirths) {
			if(birth.getGender().equals("M"))
				maleBirths.add(birth);
			else if(birth.getGender().equals("F"))
				femaleBirths.add(birth);
		}
		
		System.out.println("Total records: " + allBirths.size());
		System.out.println("Male records: " + maleBirths.size());
		System.out.println("Female records: " + femaleBirths.size());
		
		mergeSort(maleBirths, 0, maleBirths.size() - 1);
		mergeSort(femaleBirths, 0, femaleBirths.size() - 1);
		
		System.out.println("Sorting complete!");
		
		exportToCSV(maleBirths, "male_births_sorted.csv");
		exportToCSV(femaleBirths, "female_births_sorted.csv");
		
		System.out.println("Export complete!");
	}
	
	static void merge(ArrayList<DayBirth> arr, int f, int m, int l){
		int n1 = m - f + 1;
		int n2 = l - m;
		DayBirth[] L = new DayBirth[n1];
		DayBirth[] R = new DayBirth[n2];
		
		for(int i = 0; i < n1; i++){
			L[i] = arr.get(f + i);
		}
		for(int i = 0; i < n2; i++){
			R[i] = arr.get(m + 1 + i);
		}
		
		int i = 0, j = 0;
		int k = f;
		
		while(i < n1 && j < n2){
			if(L[i].getBirths() <= R[j].getBirths()){
				arr.set(k, L[i]);
				i++;
			}
			else{
				arr.set(k, R[j]);
				j++;
			}
			k++;
		}
		
		while(i < n1){
			arr.set(k, L[i]);
			i++;
			k++;
		}
		
		while(j < n2){
			arr.set(k, R[j]);
			j++;
			k++;
		}
	}
	
	static void mergeSort(ArrayList<DayBirth> arr, int f, int l){
		if(f < l){
			int m = f + (l - f) / 2;
			mergeSort(arr, f, m);
			mergeSort(arr, m + 1, l);
			merge(arr, f, m, l);
		}
	}
	
	public static final String COMMA_DELIMITER = ",";
	
	static ArrayList<DayBirth> readFile() throws Exception {
		ArrayList<DayBirth> arr = new ArrayList<>();
		Scanner sc = new Scanner(new File("births.csv"));
		sc.nextLine();
		
		while (sc.hasNextLine()) {
			String line = sc.nextLine();
			if (line.trim().isEmpty()) continue;
			
			String[] values = line.split(COMMA_DELIMITER);
			
			if (values.length == 5){
				String yearStr = values[0].trim();
				String monthStr = values[1].trim();
				String dayStr = values[2].trim();
				String gender = values[3].trim();
				String birthsStr = values[4].trim();
				
				if (!yearStr.isEmpty() && !monthStr.isEmpty() && !dayStr.isEmpty() && !birthsStr.isEmpty() &&
				    !yearStr.equals("null") && !monthStr.equals("null") && !dayStr.equals("null") && !birthsStr.equals("null")) {
					int year = Integer.parseInt(yearStr);
					int month = Integer.parseInt(monthStr);
					int day = Integer.parseInt(dayStr);
					int births = Integer.parseInt(birthsStr);
					arr.add(new DayBirth(year, month, day, gender, births));
				}
			}
		}
		sc.close();
		
		return arr;
	}
	
	static void exportToCSV(ArrayList<DayBirth> data, String filename) throws Exception {
		PrintWriter writer = new PrintWriter(new FileWriter(filename));
		writer.println("year,month,day,gender,births");
		
		for (DayBirth birth : data) {
			writer.printf("%d,%d,%d,%s,%d\n", 
				birth.getYear(), 
				birth.getMonth(), 
				birth.getDay(), 
				birth.getGender(), 
				birth.getBirths());
		}
		
		writer.close();
		System.out.println("Exported to " + filename);
	}
}