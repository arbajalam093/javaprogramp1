class Square 
{
    public static void main(String[] args) 
    {
        print_area_of_sqr(); // call the method and output is 49
        print_perimeter_of_sqr(); // call the method and output is 32
    }   
    public static void print_area_of_sqr() // Create a method to print the area of square 
    {
        int a=7;
        int area_of_sqr=a*a;
        System.out.println(area_of_sqr);
    } 
    public static void print_perimeter_of_sqr() // Create a method to print the perimeter of square
    {
        int a=8;
        int perimeter=4*a;
        System.out.println(perimeter);
    }
}
