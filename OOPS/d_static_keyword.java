class Student{
    int roll ;
    String name;
    double percent;
    static int noStudents;
Student( String name , int roll ,double percent ){
    this.roll=roll;
    this.name=name;
    this.percent=percent;
    noStudents++;
}
}


public class d_static_keyword {
    public static void main(String[] args) {
        Student s1 = new Student("t",43,32.2);
        System.out.println(s1.name);
        System.out.println(s1.roll); 
        System.out.println(s1.percent); 
        System.out.println(s1.noStudents); 
        Student s2 = new Student("Bt",3,54.3);
        System.out.println(s2.name);
        System.out.println(s2.roll);
        System.out.println(s2.percent); 
        System.out.println(s2.noStudents); 
    }
}
