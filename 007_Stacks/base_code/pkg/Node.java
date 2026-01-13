package pkg;
import java.util.Scanner;
import java.util.Random;


public class Node {
	Node next;
	String data;

	public Node(String data) {
		next = null;
		this.data = data;
	}
	public void setNext(Node next){
		this.next = next;
	}
	public String getData(){
		return data;
	}	
	public Node getNext(){
		return next;
	}
}
