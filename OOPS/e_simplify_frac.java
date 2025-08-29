class Fraction {
    int num;
    int den;
    public static Fraction add(Fraction f1 , Fraction f2){
         int numerator = f1.num * f2.den + f2.num *f1.den ;
         int denominator = f1.den * f2.den;
         Fraction f3 = new Fraction(numerator, denominator);
           return f3;
    }
         public  static int gcd(int x,int y){
            if(y == 0){
                return x;
            }
                return gcd(y,x%y);
        }
    Fraction(int num, int den) {
        this.num = num;
        this.den = den;
        simplify();
    }
    public void simplify(){
        int hcf = gcd(num,den);
        num /= hcf;
        den /= hcf; 

    }
}

public class e_simplify_frac {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(4, 12);
        System.out.println(f1.num + "/" + f1.den);
        Fraction f2 = new Fraction(5,120);
        System.out.println(f2.num + "/" + f2.den);
        Fraction f3 = Fraction.add(f1,f2);
        System.out.println(f1.num + "/" + f1.den + "+" + f2.num + "/" + f2.den + "=" + f3.num + "/" + f3.den);

       

    }
}
