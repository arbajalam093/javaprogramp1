class Product1
{
    public String prod_name="aaaaa";
    public float prod_id=1000.11f;
    public static String comp_name="cccc";
    public static long comp_phone_no=1234567890;

    private static void company_details1()
    {
        System.out.println(comp_name);
        System.out.println(comp_phone_no);
    }
    private void product_details1()
    {
        System.out.println(prod_name);
        System.out.println(prod_id);
    }
    protected static void company_details2()
    {
        System.out.println(comp_name);
        System.out.println(comp_phone_no);
    }
    protected void product_details2()
    {
        System.out.println(prod_name);
        System.out.println(prod_id);
    }
    static void company_details3()
    {
        System.out.println(comp_name);
        System.out.println(comp_phone_no);
    }
    void product_details3()
    {
        System.out.println(prod_name);
        System.out.println(prod_id);
    }
    public static void company_details4()
    {
        System.out.println(comp_name);
        System.out.println(comp_phone_no);
    }
    public void product_details4()
    {
        System.out.println(prod_name);
        System.out.println(prod_id);
    }
    public static void main(String [] args)
    {
        System.out.println(new Product1().prod_name);
        System.out.println(new Product1().prod_id);
        System.out.println(comp_name);
        System.out.println(comp_phone_no);
        Product1 pt=new Product1();
        System.out.println(pt.prod_name);
        System.out.println(pt.prod_id);
        pt.product_details1();
        pt.product_details2();
        pt.product_details3();
        pt.product_details4();
        company_details1();
        company_details2();
        company_details3();
        company_details4();
    }
}