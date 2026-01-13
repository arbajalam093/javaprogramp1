class Costomer
{
    long cost_id=1254;
    String cost_name;
    static String comp_loc="Bihar";
    static String companyname;
    public void costomer_details()
    {
        System.out.println(cost_id);
        System.out.println(cost_name);
        // Costomer obj=new Costomer();
        // System.out.println(obj.cost_id);
        // System.out.println(obj.cost_name);
    }
    public static void comp_details()
    {
        System.out.println(comp_loc);
        System.out.println(companyname);
    }
    public static void main(String [] args)
    {
        comp_details();
        new Costomer().costomer_details();
        Costomer obj=new Costomer();
        obj.costomer_details();
        System.out.println(obj.cost_id);
        System.out.println(comp_loc);
        System.out.println(companyname);
        System.out.println(obj.cost_name);
        // create anonymous object 
        new Costomer();
        new Costomer();
        new Costomer();
        new Costomer();
        new Costomer();
        // print this anonymous object
        System.out.println(new Costomer());
        System.out.println(new Costomer());
        System.out.println(new Costomer());
        System.out.println(new Costomer());
        System.out.println(new Costomer());
        // store the refrence this object to another variable 
        Costomer a = new Costomer();
        Costomer b = new Costomer();
        Costomer c = new Costomer();
        Costomer d = new Costomer();
        Costomer e = new Costomer();

        // print these variable 

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);

    } 
}