package Stack;
public class stack {
    int top=-1;
    int n;
    int[] arr;

    public stack(int size){
        this.n=size;
        arr=new int[size];

    }
    

    public void push(int data){
        if(top==n-1){
            System.out.println("Stack Overflow");
        }
        else{
            arr[++top]=data;
        }
    }

    public void pop(){
        if(top==-1){
            System.out.println("Stack is empty");
        }
        else{
            int popped=arr[top--];
            System.out.println(popped);
            return;
        }
    }

    public void print(){
         if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        for(int i = 0;i<=top;i++){
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args){
        stack list=new stack(5);
        list.push(2);
        list.push(3);
        list.push(4);
        list.print();
    }
}

 
