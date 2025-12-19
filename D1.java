//stack program
import java.util.*;
class D1{
    public static void main(String args[])
    {
        Stack<Integer> st=new Stack<Integer>();
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println("Stack elements(pushed): "+st);
        int popped = st.pop();
        System.out.println("Popped element is: "+popped);
        System.out.println("Top most element is: "+st.peek());
        System.out.println("Is the stack empty: "+st.isEmpty());
        System.out.println("Size of the stack: "+st.size());
    }
}