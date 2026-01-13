import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		MySinglyLinkedList list = new MySinglyLinkedList();
		for(int i = 0; i<20; i++){
			list.insert(0, (int)(Math.random()*100));
		}
		for(int i = 0; i<20; i++){
			list.insert((int)(Math.random()*20), -1);
		}
		list.printList();
		for(int i = 0; i<19; i++){
			int left = list.get(i);
			int right = list.get(39-i);
			list.remove(i);
			list.insert(i, right);
			list.remove(39-i);
			list.insert(39-i, left);
		}
		list.printList();
		
	}
}
