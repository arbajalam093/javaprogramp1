class Student1
{
    private int st_roll_no=111;
    private String st_name="Arbaj ";
    private static long collage_phone_no=1234567890;
    private static String collage_name="JMS IT";

    private static void collage_details1()
    {
        System.out.println(collage_phone_no);
        System.out.println(collage_name);

    }
    private void student_details1()
    {
        System.out.println(st_name);
        System.out.println(st_roll_no);
    }
    protected static void collage_details2()
    {
        System.out.println(collage_phone_no);
        System.out.println(collage_name);

    }
    protected void student_details2()
    {
        System.out.println(st_name);
        System.out.println(st_roll_no);
    }
    static void collage_details3()
    {
        System.out.println(collage_phone_no);
        System.out.println(collage_name);
    }
    void student_details3()
    {
        System.out.println(st_name);
        System.out.println(st_roll_no);
    }
    public static void collage_details4()
    {
        System.out.println(collage_phone_no);
        System.out.println(collage_name);
    }
    public void student_details4()
    {
        System.out.println(st_name);
        System.out.println(st_roll_no);
    }

    public static void main(String [] args)
    {
        System.out.println(new Student1().st_roll_no);
        System.out.println(new Student1().st_name);
        System.out.println(collage_phone_no);
        System.out.println(collage_name);
        Student1 st=new Student1();
        st.student_details1();
        st.student_details2();
        st.student_details3();
        st.student_details4();
        collage_details1();
        collage_details2();
        collage_details3();
        collage_details4();
        System.out.println(st.st_name);
        System.out.println(st.st_roll_no);
    }
	
	public void m3()
    {
	student_details4();
	System.out.println(st_roll_no);
	collage_details4();
	
    }	    
}