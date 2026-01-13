class Rectangle
{
    public static void main(String[] args) 
    {
        print_area_of_rect(6,5); // call the method 
        print_perimeter_of_rect(9,7); // call the method 
    }   
    public static void print_area_of_rect(int a, int b) // Create a method to print the area of rectengle
    {
        int area_of_rect=a*b;
        System.out.println(area_of_rect);
    } 
    public static void print_perimeter_of_rect(int a, int b) // Create a method to print the perimeter of rectengle
    {
        int perimeter=(a+b)/2;
        System.out.println(perimeter);
    }
}
