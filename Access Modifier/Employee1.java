class Employee1
{
    protected String emp_name="Arbaj";
    protected short emp_id=123;
    protected static  String comp_name="Arbaj@123";
    protected static String comp_email="arbajalam093@gmail.com";

    private static void company_Details1()
    {
        System.out.println(comp_name);
        System.out.println(comp_email);
    }
    private void employee1_Details1()
    {
        System.out.println(emp_id);
        System.out.println(emp_name);
    }
    protected static void company_Details2()
    {
        System.out.println(comp_name);
        System.out.println(comp_email);
    }
    protected void employee1_Details2()
    {
        System.out.println(emp_id);
        System.out.println(emp_name);
    }
    static void company_Details3()
    {
        System.out.println(comp_name);
        System.out.println(comp_email);
    }
    void employee1_Details3()
    {
        System.out.println(emp_id);
        System.out.println(emp_name);
    }
    public static void company_Details4()
    {
        System.out.println(comp_name);
        System.out.println(comp_email);
    }
    public void employee1_Details4()
    {
        System.out.println(emp_id);
        System.out.println(emp_name);
    }
    public static void main(String [] args)
    {
        System.out.println(new Employee1().emp_id);
        System.out.println(new Employee1().emp_name);
        System.out.println(comp_email);
        System.out.println(comp_name);
        Employee1 ep=new Employee1();
        System.out.println(ep.emp_id);
        System.out.println(ep.emp_name);
        ep.employee1_Details1();
        ep.employee1_Details2();
        ep.employee1_Details3();
        ep.employee1_Details4();
        company_Details1();
        company_Details2();
        company_Details3();
        company_Details4();
    }
}