class Student {

    int rollNo;
    String name;

    static String college = "SRM AP";

}

public class demo {

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        s2.college = "SRM University";
		
		s1.rollNo = 1;

        System.out.println(s1.college);
        System.out.println(s2.rollNo);
    }
}