package Stack;

import java.util.Stack;

public class NextGreater{   
//     public static void main(String[] args){
//     int[] arr={8,1,3,0,0,7};
//     int[] res=new int[arr.length];
//     int last=-1;

//     for(int i=0;i<arr.length;i++){
//         res[i]=-1;
//         for(int j=i+1;j<arr.length;j++){
//             if(arr[j]>arr[i]){
//                 res[i]=arr[j];
//                 break;
//             }
//         } 
//     }
//     for(int num:res){
//         System.out.println(num);
//     }
//         System.out.println(last);
// }

public static void main(String[] args){
    int[] arr={8,1,3,0,0,7};
    int[] res=new int[arr.length];
    Stack<Integer> stack=new Stack<>();

    for(int i=0;i<arr.length;i++){
    res[i]=-1;
    }
    for(int i=0;i<arr.length;i++){
        while(!stack.isEmpty() && arr[i]>arr[stack.peek()]){
            int index=stack.pop();
            res[index]=arr[i];
        }
        stack.push(i);
    }
    for(int num: res){
        System.out.println(num);
    }
}
}


