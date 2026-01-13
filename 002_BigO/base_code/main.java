import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;


class main {
	public static void main(String args[]) {
		int [] times = {10, 100, 1000, 10000, 100000, 1000000, 10000000};
		int [] nums = new int[100];
		Stopwatch s = new Stopwatch();

		System.out.println("-------------------Test-------------------");
		System.out.println("");
		for(int i : times){
			System.out.println("Interval: " + i);
			s.start();	
			nums = new int[i];
			//  Put your method between these two comments
			randomize(nums);
			quickSort(nums, 0, nums.length-1);			//
			s.stop();
			System.out.println("Duration: " + Stopwatch.readable(s.read()));
			System.out.println("");
		}
	}
	public static void randomize(int[] arr){
		for(int i = 0; i<arr.length; i++){
			arr[i] = (int)((Math.random()*200000) + 1);
		}
	}
	public static boolean search(int[] arr){
		int num = (int)((Math.random()*200000) + 1);
		for(int i = 0; i<arr.length; i++){
			if(arr[i]==num)
				return true;
		}
		return false;
	}
	public static void bubbleSort(int[] arr){
		for(int i = 0; i<arr.length; i++){
			for(int j = 0; j<arr.length-i-1; j++){
				if(arr[j]<arr[j+1]){
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
	}
	public static void insertionSort(int[] arr){
		int i, key, j;
		for(i=1; i<arr.length; i++){
			key = arr[i];
			j = i-1;
			while(j>=0 && arr[j]>key){
				arr[j+1] = arr[j];
				j--;
			}
			arr[j+1]=key;
		}
	}
	public static void selectionSort(int[] arr){
		int i, j, m;
		for(i = 0; i <arr.length-1; i++){
			m = i;
			for(j=i+1; j<arr.length; j++){
				if(arr[j]<arr[m]){
					m = j;
				}
			}
			int temp = arr[m];
			arr[m] = arr[i];
			arr[i] = temp;
		}
	}
	static void merge(int[] arr, int f, int m, int l){
		int n1 = m - f + 1;
		int n2 = l - m;
		int[] L = new int[n1];
		int[] R = new int[n2];
		
		for(int i = 0; i < n1; i++){
			L[i] = arr[f + i];
		}
		for(int i = 0; i < n2; i++){
			R[i] = arr[m+1+i];
		}
		int i = 0, j = 0;
		int k = f;
		while(i<n1 && j<n2){
			if(L[i] <= R[j]){
				arr[k] = L[i];
				i++;
			}
			else{
				arr[k] = R[j];
				j++;
			}
			k++;
		}
		while(i<n1){
			arr[k] = L[i];
			i++;
			k++;
		}
		while(j<n2){
			arr[k] = R[j];
			j++;
			k++;
		}
	}
	
	static void mergeSort(int[] arr, int f, int l){
		if(f<l){
			int m = f + (l-1)/2;
			mergeSort(arr, f, m);
			mergeSort(arr, m=1, f);
			merge(arr, f, m, l);
		}
	}
	
	static void quickSort(int[] arr, int l, int h){
		if(l<h){
			int pivotin = partition(arr, l, h);
			quickSort(arr, l, pivotin-1);
			quickSort(arr, pivotin+1, h);
		}
		else{
			return;
		}
	}
	static int partition(int[] arr, int l, int h){
		int pivot = arr[h];
		int i = l-1;
		for(int j=l; j<h-1; j++){
			if(arr[j]<=pivot){
				i = i + 1;
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		int temp = arr[i+1];
		arr[i+1] = arr[h];
		arr[h] = temp;
		return i+1;
		
	}
}

