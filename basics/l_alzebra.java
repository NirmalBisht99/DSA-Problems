public class l_alzebra {
    int a;
    int b;
    l_alzebra(int x,int y){// parameter constructor
        System.out.println("Constructor of alzebra class called");
            a=x;
            b=y;
    }
    int add(){
        int ans=a+b;                                                                                      
        return ans;
    }
    int sub(){
        return a-b;
    }
    int mul(){
        return a*b;
    }
    int div(){
        return a/b;
    }


public static void main(String[] args) {
    l_alzebra obj = new l_alzebra(5,7);
    // Scanner sc = new Scanner(System.in);
    // int x = sc.nextInt();
    // int y = sc.nextInt();

    System.out.println("Sum of Input numbers is :");
    int ans = obj.add();
    System.out.println(ans);
    System.out.println(obj.sub());
    System.out.println(obj.mul());
    System.out.println(obj.div());
    
    l_alzebra obj2 = new l_alzebra(10,9);

    System.out.println(obj2.add());
    System.out.println(obj2.sub());
    System.out.println(obj2.mul());
    System.out.println(obj2.div());
}
}
