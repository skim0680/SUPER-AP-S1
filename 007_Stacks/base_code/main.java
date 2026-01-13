import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an expression:");
		String op = sc.nextLine();
		System.out.print("Postfix: " + postfix(op));
		
	}
	public static int val(String c){
		if(c.equals("*")||c.equals("/")||c.equals("%")){
			return 2;
		}
		if(c.equals("+")||c.equals("-"))
			return 1;
		else
			return -1;
	}
	public static String postfix(String infix){
		Stackk st = new Stackk();
		String postfix = "";
		for(int i = 0; i<infix.length(); i++){
			String c = infix.substring(i, i+1);
			if(c.equals("(")){
				st.push("(");
			}
			else if(c.equals(")")){
				while(!st.isEmpty() && !(st.peek().equals("("))){
					postfix = postfix + st.pop();
				}
				st.pop();
			}
			else if(c.equals("*")||c.equals("/")||c.equals("%")||c.equals("+")||c.equals("-")){
				while(!st.isEmpty()&&!st.peek().equals("(")&&val(st.peek())>=val(c)){
					postfix = postfix + st.pop();
				}
				st.push(c);
			}
			else{
				postfix = postfix + c;
			}
		}
		while(!st.isEmpty()){
			postfix = postfix + st.pop();
		}
		return postfix;
	}
		
}
