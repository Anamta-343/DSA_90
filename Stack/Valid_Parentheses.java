package Stack;
import java.util.Stack;

public class Valid_Parentheses {
    public static boolean VParantheses(String s){
        Stack<Character> stack = new Stack<>();
        for(char ch:s.toCharArray()){
        if(ch=='[' || ch=='{' || ch=='('){
            stack.push(ch);
        }
            else{
                if(stack.isEmpty()){
                    return false;
                }
            char top=stack.pop();  
            if(ch==']' && top=='[' ||
               ch==')' && top=='(' ||
               ch=='}' && top=='{'){
                return true;
               }   
            }     
        }
        return stack.isEmpty();
    }
    public static void main(String[] args){
        String s="{[()]}";
        System.out.println(VParantheses(s));
    }
}
        
                
               

    