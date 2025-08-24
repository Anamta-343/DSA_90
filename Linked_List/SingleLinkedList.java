package Linked_List;
class SingleLinkedList{
    Node head;
    class Node{
        int data;
        Node next; 
        Node head = null; 
        
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    
    // Add - First
    public void addToFirst(int data){
        Node newNode=new Node(data);
        if(head==null){                                          
            head=newNode;
            return;
        }
        newNode.next=head;
        head = newNode;
    }

    // Add - Last
    public void addToLast(int data){
        Node newNode=new Node(data);
        if(head==null){                                          
            head=newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next=newNode;
    }

    // PRINT
    public void printList(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        Node last = null;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("NULL");

        while(last!=null){
        System.out.println(last.data+"<-");
    }
    System.out.println("null");
    }

    // DELETE - FIRST
    public void deleteFirst(){
        if(head==null){
            System.out.println("LIST IS EMPTY");
            return;
        }
        head=head.next;   
    }

    // DELETE LAST
    public void deleteLast(){
        if(head==null){
            System.out.println("LIST IS EMPTY");
            return;
        }

        if(head.next==null){
            head=null;
            return;
        }

        Node secondlast=head;
        Node last=head.next;
        while(last.next!=null){
            last=last.next;
            secondlast=secondlast.next;
        }
        secondlast.next=null;

    }

    // MID
    void midData(){
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        System .out.println(slow.data + "m");
    }


    public static void main(String[] args){
        SingleLinkedList list = new SingleLinkedList();
        list.addToFirst(7);
        list.addToFirst(6);
        list.addToFirst(5);
        list.addToFirst(4);
        list.addToFirst(3);
        list.addToFirst(2);
        list.addToFirst(1);

        list.midData();
        list.printList();

        list.addToLast(3);
        list.printList();
    }
}




    
   