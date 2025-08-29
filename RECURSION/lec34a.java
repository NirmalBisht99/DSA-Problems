public class lec34a {
    static void multiple(int a , int b){
       //base case
        if(b==1){
            System.out.print(a +" ");
            return;
        } 
        //recursive work
        multiple(a,b-1);
        
        //self work
        System.out.print(a*b + " ");
        
    }

    public static void main(String[] args) {
        int a=5;
        int b=4;
    multiple(a,b);
    }
     
}
