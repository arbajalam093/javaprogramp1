// WAJP to print 5/0 and 5%0
class Asse10
{
    public static void main(String [] args)
    {
        long l=5;
        int a=0;
        // Division of 5/0
        System.out.println(l/a);// ArithmeticException
        // Modular division of 5/0
        System.out.println(l%a);// ArithmeticException
    }
}