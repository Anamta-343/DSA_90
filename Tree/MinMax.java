package Tree;
    class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    class Build{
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

        static int Max(Node root){
            if(root==null){
                return 0;
            }
            int left=Max(root.left);
            int right=Max(root.right);
            return Math.max(root.data,Math.max(left,right));
        }
         static int Min(Node root){
            if(root==null){
                return 0;
            }
            int left=Min(root.left);
            int right=Min(root.right);
            return Math.min(root.data,Math.min(left,right));
        } 
}
public class MinMax {
  public static void main(String[] args) {
        int[] arr={1,2,4,-1,-1,-1,3,-1,-1};
        Node root=Build.buildNode(arr);
        System.out.println(Build.Max(root));
        System.out.println(Build.Min(root));
    }
}


