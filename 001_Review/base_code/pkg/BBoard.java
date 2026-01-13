package pkg;
import java.util.*;
import java.io.*;

public class BBoard {		// This is your main file that connects all classes.
	// Think about what your global variables need to be.
	Scanner sc = new Scanner(System.in);
	
	String title;
	ArrayList<User> userList;
	ArrayList<Message> msgList;
	User currentUser;
	// Default constructor that creates a board with a defaulttitle, empty user and message lists,
	// and no current user
	public BBoard() {
		title = "Amazing BBoard";
		userList = new ArrayList<>();
		msgList = new ArrayList<>();
		currentUser = null;
	}

	// Same as the default constructor except it sets the title of the board
	public BBoard(String ttl) {	
		title = ttl;
		userList = new ArrayList<>();
		msgList = new ArrayList<>();
		currentUser = null;
		
	}

	// Gets a filename of a file that stores the user info in a given format (users.txt)
	// Opens and reads the file of all authorized users and passwords
	// Constructs a User object from each name/password pair, and populates the userList ArrayList.
	public void loadUsers(String inputFile) throws FileNotFoundException {
		File myFile = new File(inputFile);
		Scanner fileScanner = new Scanner(myFile);
		while(fileScanner.hasNextLine()){
			String line = fileScanner.nextLine();
			String name = line.substring(0, line.indexOf(" "));
			line= line.substring(line.indexOf(" ")+1);
			String pass = line;
			User u = new User(name, pass);
			userList.add(u);
		}
		login();
	}

	// Asks for and validates a user/password. 
	// This function asks for a username and a password, then checks the userList ArrayList for a matching User.
	// If a match is found, it sets currentUser to the identified User from the list
	// If not, it will keep asking until a match is found or the user types 'q' or 'Q' as username to quit
	// When the users chooses to quit, sayu "Bye!" and return from the login function
	public void login(){
		boolean notlog = true;
		System.out.println(title);
		while(notlog){
		System.out.print("Enter your username ('Q' or 'q' to quit): ");
		String name = sc.nextLine();
		if(name.equals("q") || name.equals("Q")){
			System.out.println("Bye!");
			return;
		}
		System.out.print("Enter your password: ");
		String pass = sc.nextLine();
		for(int i = 0; i<userList.size(); i++){
			if(userList.get(i).check(name, pass)){
				currentUser = userList.get(i);
				System.out.println();
				System.out.println("Welcome back " + currentUser.getUsername() + "!");
				notlog = false;
				return;
			}
		}
		System.out.println("Invalid Username or Password");
		}
	}
	
	// Contains main loop of Bulletin Board
	// IF and ONLY IF there is a valid currentUser, enter main loop, displaying menu items
	// --- Display Messages ('D' or 'd')
	// --- Add New Topic ('N' or 'n')
	// --- Add Reply ('R' or 'r')
	// --- Change Password ('P' or 'p')
	// --- Quit ('Q' or 'q')
	// With any wrong input, user is asked to try again
	// Q/q should reset the currentUser to 0 and then end return
	// Note: if login() did not set a valid currentUser, function must immediately return without showing menu
	public void run(){
		if(currentUser != null){
			boolean run = true;
			while(run){
				System.out.println();
				System.out.println("Menu");
				System.out.println("  - Display Messages ('D' or 'd')");
				System.out.println("  - Add New Topic ('N' or 'n')");
				System.out.println("  - Add Reply ('R' or 'r')");
				System.out.println("  - Change Password ('P' or 'p')");
				System.out.println("  - Quit ('Q' or 'q')");
				System.out.print("Choose an action: ");
				String resp = sc.nextLine();
				System.out.println();
				if(resp.equals("d")||resp.equals("D"))
					display();
				else if(resp.equals("N")||resp.equals("n"))
					addTopic();
				else if(resp.equals("R")||resp.equals("r"))
					addReply();
				else if(resp.equals("P")||resp.equals("p"))
					setPassword();
				else if(resp.equals("Q")||resp.equals("q")){
					currentUser = null;
					return;
			}
			else{
				System.out.println("Wrong Input - Please enter another.");
				
			}
			}
		}
		else
			return;

	}

	// Traverse the BBoard's message list, and invote the print function on Topic objects ONLY
	// It will then be the responsibility of the Topic object to invoke the print function recursively on its own replies
	// The BBoard display function will ignore all reply objects in its message list
	private void display(){
		System.out.println("----------------------------------------");
		for(int i = 0; i<msgList.size(); i++){
			if(!msgList.get(i).isReply())
				msgList.get(i).print(0);
		}
		System.out.println("----------------------------------------");

	}


	// This function asks the user to create a new Topic (i.e. the first message of a new discussion "thread")
	// Every Topic includes a subject (single line), and body (single line)

	/* 
	Subject: "Thanks"
	Body: "I love this bulletin board that you made!"
	*/

	// Each Topic also stores the username of currentUser; and message ID, which is (index of its Message + 1)

	// For example, the first message on the board will be a Topic who's index will be stored at 0 in the messageList ArrayList,
	// so its message ID will be (0+1) = 1
	// Once the Topic has been constructed, add it to the messageList
	// This should invoke your inheritance of Topic to Message
	private void addTopic(){
		System.out.print("Subject: ");
		String subj = sc.nextLine();
		System.out.print("Body: ");
		String body = sc.nextLine();
		int n = msgList.size();
		Topic msg = new Topic(currentUser.getUsername(), subj, body, n+1);
		msgList.add(msg);

	}

	// This function asks the user to enter a reply to a given Message (which may be either a Topic or a Reply, so we can handle nested replies).
	//		The addReply function first asks the user for the ID of the Message to which they are replying;
	//		if the number provided is greater than the size of messageList, it should output and error message and loop back,
	// 		continuing to ask for a valid Message ID number until the user enters it or -1.
	// 		(-1 returns to menu, any other negative number asks again for a valid ID number)
	
	// If the ID is valid, then the function asks for the body of the new message, 
	// and constructs the Reply, pushing back the Reply on to the messageList.
	// The subject of the Reply is a copy of the parent Topic's subject with the "Re: " prefix.
	// e.g., suppose the subject of message #9 was "Thanks", the user is replying to that message:


	/*
			Enter Message ID (-1 for Menu): 9
			Body: It was a pleasure implementing this!
	*/

	// Note: As before, the body ends when the user enters an empty line.
	// The above dialog will generate a reply that has "Re: Thanks" as its subject
	// and "It was a pleasure implementing this!" as its body.

	// How will we know what Topic this is a reply to?
	// In addition to keeping a pointer to all the Message objects in BBoard's messageList ArrayList
	// Every Message (wheather Topic or Reply) will also store an ArrayList of pointers to all of its Replies.
	// So whenever we build a Reply, we must immediately store this Message in the parent Message's list. 
	// The Reply's constructor should set the Reply's subject to "Re: " + its parent's subject.
	// Call the addChild function on the parent Message to push back the new Message (to the new Reply) to the parent's childList ArrayList.
	// Finally, push back the Message created to the BBoard's messageList. 
	// Note: When the user chooses to return to the menu, do not call run() again - just return fro mthis addReply function. 
	private void addReply(){
		boolean val = true;
		int top = 0;
		while(val){
			System.out.print("Enter Message ID (-1 for Menu): ");
			int i = sc.nextInt();
			sc.nextLine();
			if(i>msgList.size()||i==0||i<-1){
				System.out.println("Invalid Message ID!");
			}
			else if(i==-1){
				return;
			}
			else{
				val = false;
				top = i-1;
			}
		}
		System.out.print("Body: ");
		String body = sc.nextLine();
		int ind = msgList.size();
		String parentSubj = msgList.get(top).getSubject();
		if (!parentSubj.startsWith("Re:")) {
			parentSubj = "Re: \"" + parentSubj + "\"";
		}
		Reply rep = new Reply(currentUser.getUsername(), parentSubj, body, ind + 1);
		msgList.get(top).addChild(rep);
		msgList.add(rep);
		return;
	}

	// This function allows the user to change their current password.
	// The user is asked to provide the old password of the currentUser.
	// 		If the received password matches the currentUser password, then the user will be prompted to enter a new password.
	// 		If the received password doesn't match the currentUser password, then the user will be prompted to re-enter the password. 
	// 		The user is welcome to enter 'c' or 'C' to cancel the setting of a password and return to the menu.
	// Any password is allowed except 'c' or 'C' for allowing the user to quit out to the menu. 
	// Once entered, the user will be told "Password Accepted." and returned to the menu.
	private void setPassword(){
		boolean wrong = true;
		String oldp = "";
		while(wrong){
			System.out.print("Old Password ('c' or 'C' for Menu): ");
			String old = sc.nextLine();
			boolean check = currentUser.check(currentUser.getUsername(), old);
			if(check == false){
				System.out.println("Invalid Password, please re-enter.");
			}
			else{
				wrong = false;
				oldp = old;
			}
		}
		if(oldp.equals("c") || oldp.equals("C")){
			return;
		}
		System.out.print("Please enter your new password: ");
		String newp = sc.nextLine();
		System.out.print("Password Accepted.");
		currentUser.setPassword(oldp, newp);
		return;
	}

}
