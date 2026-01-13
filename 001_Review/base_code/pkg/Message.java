package pkg;
import java.util.*;
import java.io.*;

public class Message {
	String auth;
	String subject;
	String body;
	int id;
	ArrayList<Message> childList;
	
	// Default Constructor
	public Message() {
		auth = "";
		subject = "";
		body = "";
		id = 0;
		childList = new ArrayList<>();
	}
	
	// Parameterized Constructor
	public Message(String auth, String subj, String bod, int i) {
		this.auth = auth;
		subject = subj;
		body = bod;
		id = i;
		childList = new ArrayList<>();
	}

	// This function is responsbile for printing the Message
	// (whether Topic or Reply), and all of the Message's "subtree" recursively:

	// After printing the Message with indentation n and appropriate format (see output details),
	// it will invoke itself recursively on all of the Replies inside its childList, 
	// incrementing the indentation value at each new level.

	// Note: Each indentation increment represents 2 spaces. e.g. if indentation ==  1, the reply should be indented 2 spaces, 
	// if it's 2, indent by 4 spaces, etc. 
	public void print(int indentation){
		for(int i = 0; i < indentation; i++){
			System.out.print("  ");
		}
		if(isReply()){
			System.out.println("Message #" + getId() + ": " + getSubject());
		}
		else if(!isReply()){
			System.out.println("Message #" + getId() + ": \"" + getSubject() + "\"");
		}
		for(int i = 0; i<indentation; i++){
			System.out.print("  ");
		}
		System.out.println("From " + auth + ": \"" + body + "\"");
		System.out.println();
		
		for(Message child : childList){
			child.print(indentation + 1);
		}
	}

	// Default function for inheritance
	public boolean isReply(){
		return false;
	}

	// Returns the subject String
	public String getSubject(){
		return subject;
	} 

	// Returns the ID
	public int getId(){
		return id;
	}

	// Adds a child pointer to the parent's childList.
	public void addChild(Message child){
		childList.add(child);
	}

}
