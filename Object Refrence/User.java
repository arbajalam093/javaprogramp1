class User
{
    String uname="Arbaj";
    long u_id;
    static String u_country="India";
    static String appname;
    public void user_details()
    {
        System.out.println(uname);
        System.out.println(u_id);
    }
    public static void u_comp_details()
    {
        System.out.println(u_country);
        System.out.println(appname);
    }
    public static void main(String [] args)
    {
        u_comp_details();
        System.out.println(new User().u_id);
        System.out.println(new User().uname);
        User obj=new User();
        obj.user_details();
        System.out.println(obj.uname);
        System.out.println(obj.u_id);
        System.out.println(u_country);
        System.out.println(appname);
        // create anonymous object 
        new User();
        new User();
        new User();
        new User();
        new User();
        // print this anonymous object
        System.out.println(new User());
        System.out.println(new User());
        System.out.println(new User());
        System.out.println(new User());
        System.out.println(new User());
        // store the refrence this object to another variable 
        User a = new User();
        User b = new User();
        User c = new User();
        User d = new User();
        User e = new User();

        // print these variable 

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);

    } 
}