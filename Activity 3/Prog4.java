// WAJP to print the sum of 2 integer numer which is stored in byte type container.
class Prog4
{
    public static void main(String [] args)
    {
        int a=700;
        int b=70;
        int c= a+b;
        byte d=(byte)c;
        System.out.println(d); // Data lose  
    }    
}
