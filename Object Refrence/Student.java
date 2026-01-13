class Student
{
    static int room_no;
    float fees=22000.00f;
    int roll_no;
    long phone_no;
    static String school_name="High School";
    public void student_details()
    {
        System.out.println(fees);
        System.out.println(new Student().roll_no);
        System.out.println(new Student().phone_no);
        // Student obj1=new Student();
        // System.out.println(obj1.fees);
        // System.out.println(obj1.roll_no);
        // System.out.println(obj1.phone_no);
    }
    public static void school_details()
    {
        System.out.println(room_no);
        System.out.println(school_name);
    }
    public static void main(String [] args)
    {
        school_details();
        new Student().student_details();
        Student obj=new Student();
        obj.student_details();
        System.out.println(room_no);
        System.out.println(obj.fees);
        System.out.println(obj.roll_no);
        System.out.println(obj.phone_no);
        System.out.println(school_name);
        // create anonymous object 
        new Student();
        new Student();
        new Student();
        new Student();
        new Student();
        // print this anonymous object
        System.out.println(new Student());
        System.out.println(new Student());
        System.out.println(new Student());
        System.out.println(new Student());
        System.out.println(new Student());
        // store the refrence this object to another variable 
        Student a = new Student();
        Student b = new Student();
        Student c = new Student();
        Student d = new Student();
        Student e = new Student();

        // print these variable 

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);

    } 

}