class Student {
    String name;
    int roll_no;
    double percent;
}

class a_basic {
    public static void main(String[] args) {
        Student x = new Student();
        x.name = "Nirmal";
        x.roll_no = 21;
        x.percent = 99.9;

        System.out.println(x.name);
        System.out.println(x.roll_no);
        System.out.println(x.percent);
    }

}