public class lec37b {
    static void findallindex(int [] a ,int n, int target , int idx){
        // base case
        if(idx >=n) {
              return;
        }
        //self work
        if(a[idx]==target){
             System.out.println(idx);
        }
        // recursive work
        findallindex( a , n ,  target ,  idx+1); 
        }

                         
public static void main(String [] args) {
        int a [] = {1,4,7,5,4,3,4,5};
        int target=4;

        findallindex(a,a.length,target,0);
       
    }
}


