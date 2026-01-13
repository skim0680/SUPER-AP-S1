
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
		
		quickSort(maleBirths, 0, maleBirths.size() - 1);
		quickSort(femaleBirths, 0, femaleBirths.size() - 1);
		
		System.out.println("Sorting complete!");
		
		exportToCSV(maleBirths, "male_births_sorted.csv");
		exportToCSV(femaleBirths, "female_births_sorted.csv");
		
		System.out.println("Export complete!");
	}
	
	static int partition(ArrayList<DayBirth> arr, int low, int high){
		int pivot = arr.get(high).getBirths();
		int i = low - 1;
		
		for(int j = low; j < high; j++){
			if(arr.get(j).getBirths() <= pivot){
				i++;
				DayBirth temp = arr.get(i);
				arr.set(i, arr.get(j));
				arr.set(j, temp);
			}
		}
		
		DayBirth temp = arr.get(i + 1);
		arr.set(i + 1, arr.get(high));
		arr.set(high, temp);
		
		return i + 1;
	}
	
	static void quickSort(ArrayList<DayBirth> arr, int low, int high){
		if(low < high){
			int pi = partition(arr, low, high);
			quickSort(arr, low, pi - 1);
			quickSort(arr, pi + 1, high);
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