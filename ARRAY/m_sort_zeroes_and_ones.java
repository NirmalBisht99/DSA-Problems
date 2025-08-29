package ARRAY;

public class m_sort_zeroes_and_ones {

    static void sortZeroes(int [] arr){
            int i=0;
            int j=arr.length-1; 
            while(i<j){
                if(arr[i]==1 && arr[j]==0){
                    int temp = arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                    i++;
                    j--;
                }
                else if(arr[i]==0){
                    i++;
                }
                else{
                    j--;
                }
  }   }
  //    int zeroes=0;
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]==0){
        //         zeroes++;
        //     }
        // }
        // for(int i=0 ; i<arr.length ; i++){
        //     if(i<zeroes){
        //         arr[i]=0;
        //     }
        //     else{
        //         arr[i]=1;
        //     }
        // }

    
    public static void main(String[] args) {
        int [] arr ={0,1,1,0,0,0,1,0};
        sortZeroes(arr);
        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");

    }
}
}
