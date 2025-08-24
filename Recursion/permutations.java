public class permutations {
    public static int factorial(int n){
        if(n==1){
        return 1;
        }
        else{
        int f = n*factorial(n-1);
        return f;
        }
        
    }

    public static int permutation(int n, int r) {
        return factorial(n) / factorial(n - r);
    }
    public static void main(String[] args){
        System.out.println(permutation(5,3));
    }
}
