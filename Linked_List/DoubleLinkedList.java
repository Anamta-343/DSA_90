package Linked_List;

public class DoubleLinkedList {
    Node head;
    class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    
    // ADD - FIRST
    public void addToFirst(int data){
        Node newNode=new Node(data);
        if(head==null){                                          
            head=newNode;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head = newNode;
    }

    // PRINT
    void printList(){
    Node temp=head;
    Node last=null;
    while(temp!=null){
        System.out.println(temp.data+"->");
        last=temp;
        temp=temp.next;
    }
    System.out.println("null");
    System.out.println();

    while(last!=null){
        System.out.println(last.data+"<-");
    }
    System.out.println("null");
}


    // MID
    void midData(){
        if(head==null){
            return;
        }
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        System .out.println(slow.data + "is mid");
    }

    // SEARCH
    // void Search(int data){
    //     Node curr=head;
    //     while(curr!=data){
    //         if(curr==data){
    //             System.out.println("found"+data);
    //             return;
    //         }
    //         curr=curr.next;
    //     }
    // }
    
    

    public static void main(String[] args){
        DoubleLinkedList list= new DoubleLinkedList();
        list.addToFirst(5);
        list.addToFirst(20);
        list.printList();
        list.midData();
        // list.Search(5);
    }

}
