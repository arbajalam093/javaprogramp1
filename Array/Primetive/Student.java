class Student 
{

	public static void main(String [] args)
	{

		Student s1=new Student();
		Student s2=new Student();
		Student s3=new Student();
		Student s4=new Student();
		Student s5=new Student();
		Student s6=new Student();
		Student [] name={s1,s2,s3,s4,s5,s6};
		// Access the refrence of variable name
		System.out.println(name); 
		//  Length of array
		System.out.println(name.length);
		// Access of the refrence of object 
		System.out.println(name[0]);
		System.out.println(name[1]);
		System.out.println(name[2]);
		System.out.println(name[3]);
		System.out.println(name[4]);
		System.out.println(name[5]);
		System.out.println(name[6]);
		

	}

}