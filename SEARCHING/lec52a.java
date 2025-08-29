package SEARCHING;

public class lec52a {
      static boolean isDivisionPossible(int [] a , int m ,int mxChocAllowed){
        int noOfStu=1;
        int choc=0;
        for(int i=0;i<a.length;i++){
          if(a[i] > mxChocAllowed) return false;
          if(choc +a[i] <= mxChocAllowed){
             choc+=a[i];
          }
          else{
            noOfStu++;
            choc = a[i];
          }
        }

        // if(noOfStu>m) return false;
        //   return true;
        return noOfStu<=m;
         
      }
      static int DistributeChocolates(int [] a ,int m){
        if(a.length<m){
          return -1;
        }
        int ans=0 , st=1, end =(int)1e9;

        while (st<=end) {
          int mid = st + (end-st)/2;
          if(isDivisionPossible(a,m,mid)){
            ans =mid;
            end=mid-1;   
          }else{
            st=mid+1;
          }
          
        }
        return ans;
      }
      public static void main(String[] args) {
        int [] a ={5,3,1,4,2};
        int students = 3; 
        System.out.println(DistributeChocolates(a,students));
        
      }           
  
}
