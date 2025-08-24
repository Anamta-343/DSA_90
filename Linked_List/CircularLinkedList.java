package Linked_List;

public class CircularLinkedList {
    Node head;
    Node tail;
    class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public void addToFirst(int data){
        Node newNode=new Node(data);
        if(head==null){                                          
            head=newNode;
            tail=newNode;
            tail.next=head;
            return;
        }
        newNode.next=head;
        tail.next=newNode;
        tail=newNode;
        tail.next=head;
        
    }

    // PRINT
    public void printList(){
        Node temp=head;
         if(head==null){
            System.out.println("List is empty");
            return;
        }
        
        if(head!=null)
        do{
            System.out.println(temp.data+"->");
            temp=temp.next;}
            while(temp!=head);
       
    }



    
    public static void main(String[] args){
        CircularLinkedList list = new CircularLinkedList();
        list.addToFirst(7);
        list.addToFirst(6);
        list.addToFirst(5);
        list.addToFirst(4);
        list.addToFirst(3);
        list.addToFirst(2);
        list.addToFirst(1);

        list.printList();
    }
    
}
        