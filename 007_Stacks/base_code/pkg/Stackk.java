package pkg;
import java.util.Scanner;
import java.util.Random;


public class Stackk {
	/*  LAST IN FIRST OUT  */
	Node top;

	/* 
		Postcondition: The top will be null.
	*/
	public Stackk() {
		top = null;
	}

	/*
		Insert a new Node on top of the stack
	*/
	public void push(String data){
		Node ne = new Node(data);
		ne.setNext(top);
		top = ne;
	}

	/*
		Removes the top node of the stack
	*/
	public String pop(){
		if(top==null)
			return null;
		Node no = top;
		top = top.getNext();
		return no.getData();
	}

	/*
		Returns the top value of the stack. Doesn't pop. 
	*/
	public String peek(){
		if(top==null)
			return null;
		return top.getData();

	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty(){
		if(top==null){
			return true;
		}
		return false;

	}
}
