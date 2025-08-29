class Student{
    public String name;
    private int rno;
    double percent;

    public int getRno(){
        return rno;
    }
    public void setRno(int rno){
        this.rno = rno;
    }
} 







public class b_getter_setter {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name="Nirmal";
        s1.percent = 98.9;
        s1.setRno(45);
        System.out.println(s1.name);
        System.out.println(s1.getRno());
    }

}
