
public class lec33b {
    // static int pow(int p,int q){
    //     if(q==1){
    //         return p;
    //     } 
    //     return pow(p,q-1) * p;
    // }
    static int pow(int p,int q){
        if(q==0){
            return 1;
        }
        int smallPow = pow(p,q/2);
        if(q % 2 == 0 ){
            return smallPow * smallPow ;
        }
        else{
            return p * smallPow * smallPow;
        }

    }
     public static void main(String[] args) {
        int a=5;
        int b=2;
       System.out.println( pow(a,b));
     }
}
