import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		/*
			Create an ArrayList of 100 Nodes
			Store random integers in each of them
			Print out all of the values
		*/
		ArrayList<Node> arr = new ArrayList<>();
		arr.add(new Node((int)(Math.random()*100)));
		for(int i = 1; i<100; i++){
			Node no = new Node((int)(Math.random()*100));
			arr.add(no);
			arr.get(i-1).setNext(no);
			System.out.print(no.getData() + " ");
		}

	}
}
