package Tree;

public class BST {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class Build {

        public Node build(Node root, int val){
            if (root == null) {
                return new Node(val);
            }
            if (val < root.data) {
                root.left = build(root.left, val);
            } else {
                root.right = build(root.right, val);
            }
            return root;
        }

        public void postorder(Node root){
            if (root == null) {
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }

        public int countLeafNodes(Node root){
            if (root == null) {
                return 0;
            }
            if (root.left == null && root.right == null) {
                return 1;
            }
            return countLeafNodes(root.left) + countLeafNodes(root.right);
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 1, 2, 4, 5, 6, 7};
        Build tree = new Build();
        Node root = null;
        for (int val : arr) {
            root = tree.build(root, val);
        }
        tree.postorder(root);
        System.out.println();

        int leafCount = tree.countLeafNodes(root);
        System.out.println("Leaf Nodes Count: " + leafCount);
    }
}
