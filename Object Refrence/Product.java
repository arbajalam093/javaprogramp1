class Product
{
    String prod_name;
    float prod_price;
    static String companyname;
    static double comp_phone_no; 
    public void product_details()
    {
        System.out.println(prod_name);
        System.out.println(prod_price);
        // Product p=new Product();
        // System.out.println(p.prod_name);
        // System.out.println(p.prod_price);
    }
    public static void comp_details()
    {
        System.out.println(companyname);
        System.out.println(comp_phone_no);
    }
    public static void main(String [] args)
    {
        comp_details();
        Product obj=new Product();
        obj.product_details();
        System.out.println(obj.prod_name);
        System.out.println(obj.prod_price);
        System.out.println(companyname);
        System.out.println(comp_phone_no);
        // create anonymous object 
        new Product();
        new Product();
        new Product();
        new Product();
        new Product();
        // print this anonymous object
        System.out.println(new Product());
        System.out.println(new Product());
        System.out.println(new Product());
        System.out.println(new Product());
        System.out.println(new Product());
        // store the refrence this object to another variable 
        Product a = new Product();
        Product b = new Product();
        Product c = new Product();
        Product d = new Product();
        Product e = new Product();

        // print these variable 

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);

    } 
}