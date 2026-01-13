class Power
{
    public static void main(String[] args)
    {
        printsqr();  // method call for square output is 64
        printcube();  // method call for cube output is 125
    }
    public static void printsqr() // Create a method for to print a number of square 
    {
        int num=8;
        int sqr=num*num;
        System.out.println(sqr);
    }
    public static void printcube() // Create a method to print a number of cube 
    {
        int num=5;
        int cube=num*num*num;
        System.out.println(cube);    
    }
}