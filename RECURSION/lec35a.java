
public class lec35a {
    static int igcd(int x , int y){ // iterative gcd
            while(x%y != 0){
                int rem = x%y ;
                x=y ;
                y=rem;
            }
            return y;
    }

    static int rgcd(int x , int y){ // recursive gcd
        if(y== 0){
            return x;
        }
        return rgcd(y , x%y);
    }
    public static void main(String[] args) {
          int x=15,y=24;
          System.out.println(igcd(x, y));
          System.out.println(rgcd(x, y));
          }
    }

