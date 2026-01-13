class Square 
{
    public static void main(String[] args) 
    {
        print_area_of_sqr(6); // call the method 
        print_perimeter_of_sqr(8); // call the method
    }   
    public static void print_area_of_sqr(int a) // Create a method to print the area of square 
    {
        int area_of_sqr=a*a;
        System.out.println(area_of_sqr);
    } 
    public static void print_perimeter_of_sqr(int a) // Create a method to print the perimeter of square
    {
        int perimeter=4*a;
        System.out.println(perimeter);
    }
}