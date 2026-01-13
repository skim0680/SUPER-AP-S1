package pkg;
import java.util.Scanner;
import java.util.Random;


public class MySinglyLinkedList {
	Node head;

	/* 
		Postcondition: The head will be null 
	*/
	public MySinglyLinkedList() {
		head = null;
	}

	/* 
		Receives an integer position, searches through the SinglyLinkedList for the position and returns the data at that positon
	   	If the position doesn't exist, it returns -1
	*/ 
	public int get(int pos){
		Node no = head;
		int po = 0;
		while(no != null){
			if(po == pos){
				return no.getData();
			}
			no = no.getNext();
			po++;
		}
		return -1;
	}

	/*
		Insert a new Node at the given position with the data given
	*/
	public void insert(int pos, int data){
		Node mo = new Node(data);
		if(pos==0){
			mo.setNext(head);
			head = mo;
			return;
		}
		Node no = head;
		int po = 0;
		while(no!=null && po<pos-1){
			no = no.getNext();
			po++;
		}
		if(no != null){
			mo.setNext(no.getNext());
			no.setNext(mo);
		}
	}

	/*
		Remove the node at the given position
		If no position exists, don't change the list
	*/
	public void remove(int pos){
		if(pos==0&&head!=null){
			head = head.getNext();
			return;
		}
		Node no = head;
		int po = 0;
		while(no!=null && po<pos-1){
			no = no.getNext();
			po++;
		}
		if(no!=null&&no.getNext()!=null){
			no.setNext(no.getNext().getNext());
		}
	}

	/*
		Print all data values in the LinkedList 
	*/
	public void printList(){
		Node no = head;
		System.out.println("----------------------------------------------");
		while(no!=null){
			System.out.println(no.getData());
			no = no.getNext();
		}
		System.out.println("----------------------------------------------");

	}
}
