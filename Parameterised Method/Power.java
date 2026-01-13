class Power
{
    public static void main(String[] args)
    {
        printsqr(4);  // method call for square 
        printcube(7);  // method call for cube 
    }
    public static void printsqr(int num) // Create a method for to print a number of square 
    {
        int sqr=num*num;
        System.out.println(sqr);
    }
    public static void printcube(int num) // Create a method to print a number of cube 
    {
        int cube=num*num*num;
        System.out.println(cube);    
    }
}