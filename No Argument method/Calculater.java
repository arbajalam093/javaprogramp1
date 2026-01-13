class Calculater
{
    public static void main(String[] args)
    {
        printadd(); // Call method and output is 10 
        printdiv(); // Call method and output is 9
        printmult(); // Call method and output is 54 
        printsub(); // Call method and output is 12
    }
    public static void printadd()
    {
        int num1=6;
        int num2=4;
        int add=num1+num2;
        System.out.println(add);
    }
    public static void printsub()
    {
        int num1=16;
        int num2=4;
        int sub=num1-num2;
        System.out.println(sub);
    }
    public static void printmult()
    {
        int num1=6;
        int num2=9;
        int mult=num1*num2;
        System.out.println(mult);
    }
    public static void printdiv()
    {
        int num1=36;
        int num2=4;
        int div=num1/num2;
        System.out.println(div);
    }
}