class User1
{
    // Create the default variable 
    int u_id;
    double u_sal=22100.00;
    static char grade_level='A';
    static int total_user=55;
    // create thd private stativ method 
    private static void user_Details1()
    {
        System.out.println(grade_level);
        System.out.println(total_user);
    }
    // create the private non static method 
    private void comp_Req_Details1()
    {
        System.out.println(u_id);
        System.out.println(u_sal);
    }
    // create the protected static method
    protected  static void user_Details2()
    {
        System.out.println(grade_level);
        System.out.println(total_user);
    }
    // create protected non static method
    protected void comp_Req_Details2()
    {
        System.out.println(u_id);
        System.out.println(u_sal);
    }
    // create the public static method 
    public static void user_Details3()
    {
        System.out.println(grade_level);
        System.out.println(total_user);
    }
    // create the public non static method
    public void comp_Req_Details3()
    {
        System.out.println(u_id);
        System.out.println(u_sal);
    }
    // create the default static method 
    static void user_Details4()
    {
        System.out.println(grade_level);
        System.out.println(total_user);
    }
    // create the default non static method  
    void comp_Req_Details4()
    {
        System.out.println(u_id);
        System.out.println(u_sal);
    }
    // call the all methods and static and non static variable in main method 
    public static void main(String [] args)
    {
        System.out.println(new User1().u_id);
        System.out.println(new User1().u_sal);
        System.out.println(grade_level);
        System.out.println(total_user);
        User1 u=new User1();
        System.out.println(u.u_id);
        System.out.println(u.u_sal);
        user_Details1();
        u.comp_Req_Details1();
        user_Details2();
        u.comp_Req_Details2();
        user_Details3();
        u.comp_Req_Details3();
        user_Details4();
        u.comp_Req_Details4();
    }
}