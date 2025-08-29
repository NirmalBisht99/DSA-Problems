class Student{
    String name;
    int roll;
    Student(String name ,int roll){ 
        this.name = name;
        this.roll = roll;
    }
}
public class c_constructor {
    public static void main(String[] args) {
       Student s1 = new Student("Bisht",43);
       s1.name="Radhe Shyam";
       Student s2 = new Student("Bt",3);
        System.out.println(s1.name);
        System.out.println(s1.roll);
        System.out.println(s2.name);
        System.out.println(s2.roll);
    }
}
