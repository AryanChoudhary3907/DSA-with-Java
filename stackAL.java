import java.util.ArrayList;


public class stackAL {
    static class Stack{
        ArrayList<Integer> list = new ArrayList<>();

        public void push(int data){
            list.add(data);
        }

        public boolean isEmpty(){
            return list.size() == 0;
        }

        public int  pop (){
            if(isEmpty()){
                System.out.println("Stack is Empty!");
              return -1;
            }
            int top = list.remove(list.size()-1);

            return top;
        }

        public int peek(){
            if(isEmpty()){
                System.out.println("Stack is empty");
                return -1;
            }

            return list.get(list.size()-1);
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack ();
        s.push(4);
        s.push(3);
        s.push(2);
        s.push(1);

        while(!s.isEmpty()){

            System.out.println(s.peek());
            s.pop();
        }
    }
}
