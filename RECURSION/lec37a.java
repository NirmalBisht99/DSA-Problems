

 class lec37a{
    static int search(int [] a ,int n, int target , int idx){
        // base case
        if(idx >=n) {
              return -1;
        }
        //self work
        if(a[idx]==target){
             return idx;
        }
        // recursive work
        return search( a , n ,  target ,  idx+1); 
        }

                         
public static void main(String [] args) {
        int a [] = {1,2,3,4,5};
        int target=5;

     System.out.println(search(a,a.length,target,0));
       
    }
}
