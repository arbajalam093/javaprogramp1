class Calculater
{
    public static void main(String[] args)
    {
        printadd(5,12); // Call method and output is 17 
        printdiv(15,3); // Call method and output is 5
        printmult(5,4); // Call method and output is 20 
        printsub(20,15); // Call method and output is 5
    }
    public static void printadd(int num1, int num2)
    {
        int add=num1+num2;
        System.out.println(add);
    }
    public static void printsub(int num1, int num2)
    {
        int sub=num1-num2;
        System.out.println(sub);
    }
    public static void printmult(int num1, int num2)
    {
        int mult=num1*num2;
        System.out.println(mult);
    }
    public static void printdiv(int num1, int num2)
    {
        int div=num1/num2;
        System.out.println(div);
    }
}