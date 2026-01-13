class Employee
{
    short ep_id=2541;
    String ename;
    long ep_phone_no;
    static int room_no;
    static String comp_name="Arbaj";
    public void emp_details()
    {
        System.out.println(ep_id);
        System.out.println(ename);
        System.out.println(ep_phone_no);
        // Employee ep=new Employee();
        // System.out.println(ep.ename);
        // System.out.println(ep.ep_id);
        // System.out.println(ep.ep_id);
    }
    public static void comp_details()
    {
        System.out.println(room_no);
        System.out.println(comp_name);
    }

    public static void main(String [] args)
    {
        comp_details();
        Employee obj=new Employee();
        obj.emp_details();
        System.out.println(obj.ep_id);
        System.out.println(obj.ep_phone_no);
        System.out.println(room_no);
        System.out.println(obj.ename);
        // create anonymous object 
        new Employee();
        new Employee();
        new Employee();
        new Employee();
        new Employee();
        // print this anonymous object
        System.out.println(new Employee());
        System.out.println(new Employee());
        System.out.println(new Employee());
        System.out.println(new Employee());
        System.out.println(new Employee());
        // store the refrence this object to another variable 
        Employee a = new Employee();
        Employee b = new Employee();
        Employee c = new Employee();
        Employee d = new Employee();
        Employee e = new Employee();

        // print these variable 

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);

    } 
}