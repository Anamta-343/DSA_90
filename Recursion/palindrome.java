public class palindrome{
    public static int Pd(String st,int s,int e){
        if(s>=e){
            return 1;
        }
        if(st.charAt(e)!=st.charAt(s)){
            return 0 ;
        }
        else{
            return Pd(st,s+1,e-1);
        }
    }
    public static void main(String[] args){
        String st="MADAM";
        System.out.println(Pd(st,0,st.length()-1));
    }
}