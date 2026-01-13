class Student
{	

	public static void m1(Student s)
	{
	System.out.println("hello world");
	System.out.println(s);
	}

	public static void main (String[] args)
	{
	Student s1 = new Student();
	m1(s1);
	}
}