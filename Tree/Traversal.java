package Tree;

import java.util.LinkedList;
import java.util.Queue;

public class Traversal {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class Build{
        static int id=-1;
        public static Node buildNode(int arr[]){
            id++;
            if(arr[id]==-1){
                return null;
            }
            Node newNode = new Node(arr[id]);
            newNode.left=buildNode(arr);
            newNode.right=buildNode(arr);

            return newNode;
        }

        public static void inorder(Node root){
         if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
     }

        public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

        public static void postorder(Node root){
         if(root==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public static void levelwise(Node root){
        if (root == null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node currNode = q.poll();
            System.out.print(currNode.data + " ");

            if (currNode.left != null) {
                q.add(currNode.left);
            }
            if (currNode.right != null) {
                q.add(currNode.right);
            }
        }
    }


     static int countofnodes(Node root){
        if(root==null){
            return 0;
        }
        int leftNodes=countofnodes(root.left);
        int rightNodes=countofnodes(root.right);

        return leftNodes+rightNodes+1;
    }

    public static int sumofnodes(Node root){
        if(root==null){
            return 0;
        }
        int leftNodes=sumofnodes(root.left);
        int rightNodes=sumofnodes(root.right);

        return leftNodes+rightNodes+root.data;
    } 
}

public static void main(String[] args) {
        int[] arr={1,2,4,-1,-1,-1,3,-1,-1};
        Node root=Build.buildNode(arr);
        Build.preorder(root);
        System.out.println();
        Build.inorder(root);
         System.out.println();
        Build.postorder(root);
         System.out.println();
         Build.levelwise(root);
         System.out.println();
        System.out.println(Build.sumofnodes(root));
         System.out.println();
        System.out.println(Build.countofnodes(root));
    }
}
    

