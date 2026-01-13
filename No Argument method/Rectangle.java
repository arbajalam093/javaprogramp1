class Rectangle
{
    public static void main(String[] args) 
    {
        print_area_of_rect(); // call the method and output is 63
        print_perimeter_of_rect(); // call the method and output is 7
    }   
    public static void print_area_of_rect() // Create a method to print the area of rectengle
    {
        int a=7;
        int b=9;
        int area_of_rect=a*b;
        System.out.println(area_of_rect);
    } 
    public static void print_perimeter_of_rect() // Create a method to print the perimeter of rectengle
    {
        int a=8;
        int b=6;
        int perimeter=(a+b)/2;
        System.out.println(perimeter);
    }
}
