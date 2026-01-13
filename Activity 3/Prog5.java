// WAJP to print the sum of 2 integer numer which is stored in short type container.
class Prog5
{
    public static void main(String [] args)
    {
        int a=253325;
        int b=205543;
        int c=a+b;
        short s=(short) c;
        System.out.println(s); // Data lose
    }
}
