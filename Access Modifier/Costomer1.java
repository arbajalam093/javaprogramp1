class Costomer1
{
    // Create private variable and static ,non static 
    private int cost_id=111;
    private String cost_name="arbaj";
    private static String comp_email="arbaj@123";
    private static  long comp_no=1234567890;
    // create  protected variable and static , non static 
    protected long cost_phone_no=01234567;
    protected String cost_email="alam@321";
    protected static char comp_grade='A';
    protected static String comp_address="Bihar";
    // create public variable and static , non static 
    public double cost_sal=2200.00;
    public String cost_city="Dihli";
    public static String comp_city="London";
    public static boolean comp_is_online=true;
    // create the default variable and static ,non static 
    String cost_gender="Male";
    boolean cost_is_active=false;
    static String cost_is_loyel="Yes";
    static int total_cost=500;
    
    // create a private static and non static method 
    private static void costomer_Details1()
    {
        System.out.println(comp_email);
        System.out.println(comp_no);
    }
    private void company_req_Details1()
    {
        System.out.println(cost_id);
        System.out.println(cost_name);
    }  
    // create a protected static and non static method 
    protected static void costomer_Details2()
    {
        System.out.println(comp_grade);
        System.out.println(comp_address);
    }  
    protected void Company_req_Details2()
    {
        System.out.println(cost_phone_no);
        System.out.println(cost_email);
    }
    // create a public static and non static method 
    public static void costomer_Details3()
    {
        System.out.println(comp_city);
        System.out.println(comp_is_online);
    }
    public void company_req_Details3()
    {
        System.out.println(cost_city);
        System.out.println(cost_sal);
    }
    // create a default static and non static method
    static void costomer_Details4()
    {
        System.out.println(cost_is_loyel);
        System.out.println(total_cost);
    }
    void company_req_Details4()
    {
        System.out.println(cost_gender);
        System.out.println(cost_is_active);
    }
    // create the main method to call all the method and vriable
    public static void main(String [] args)
    {
      Costomer1 ct=new Costomer1();
      ct.company_req_Details1();
      ct.Company_req_Details2();
      ct.company_req_Details3();
      ct.company_req_Details4();
      costomer_Details1();
      costomer_Details2();
      costomer_Details3();
      costomer_Details4(); 
      System.out.println(ct.cost_id);
      System.out.println(ct.cost_name);
      System.out.println(ct.cost_phone_no); 
      System.out.println(ct.cost_email);
      System.out.println(ct.cost_sal);
      System.out.println(ct.cost_city);
      System.out.println(ct.cost_gender);
      System.out.println(ct.cost_is_active);
      System.out.println(comp_email);
      System.out.println(comp_no);
      System.out.println(comp_grade);
      System.out.println(comp_address);
      System.out.println(comp_city);
      System.out.println(comp_is_online);
      System.out.println(cost_is_loyel);
      System.out.println(total_cost);
    }
}