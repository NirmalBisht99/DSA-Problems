public class accessmodi {

    public String str_1 = "Nirmal";

    void printfromclass(){
        System.out.println("within class " + str_1);

    }
    public static void main(String[] args) {

        accessmodi obj = new accessmodi();
        obj.printfromclass();
        System.out.println(obj.str_1);
        outsideclass obj2 = new outsideclass();
        obj2.printfromoutsideclass();
    }
}
class outsideclass{
    void printfromoutsideclass(){
        accessmodi obj3 = new accessmodi();
        System.out.println("within package outside class:" + obj3.str_1);
    }

}
 