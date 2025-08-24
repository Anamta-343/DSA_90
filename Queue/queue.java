package Queue;
public class queue {
    int[] arr;
    int front = 0;
    int rear = -1;

    public queue(int n) {
        arr = new int[n];
    }

    public void enqueue(int data) {
        if (rear == arr.length - 1) {
            System.out.println("Queue is full");
            return;
        }
        arr[++rear] = data;
    }

    public int dequeue() {
        if (front > rear) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front++];
    }

    public void display() {
        if (front > rear) {
            System.out.println("Queue is empty");
            return;
        }
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        queue q = new queue(3);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40); 
        q.display();   
        q.dequeue();
        q.display();   
    }
}


