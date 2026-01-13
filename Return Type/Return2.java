class Return2
{
	// creating the static method of primitive data 
	public static byte m1()
	{	
		System.out.println("static primitive data");
		System.out.println("METHOD m1");
		return 5;
	}

	public static short m2()
	{
		System.out.println("METHOD m2");
		return 5;
	}

	public static int m3()
	{
		System.out.println("METHOD m3");
		return 5;
	}

	public static long m4()
	{
		System.out.println("METHOD m4");
		return 5L;
	}

	public static float m5()
	{
		System.out.println("METHOD m5");
		return 5.5f;
	}

	public static double m6()
	{
		System.out.println("METHOD m6");
		return 5.54f;
	}

	public static char m7()
	{
		System.out.println("METHOD m7");
		return 'a';
	}

	public static boolean m8()
	{
		System.out.println("METHOD m8");
		return true;
	}
	
	// creating 8 non static method

	public byte m9()
	{
		System.out.println("METHOD m9");
		return 5;
	}

	public short m10()
	{
		System.out.println("METHOD m10");
		return 5;
	}

	public int m11()
	{
		System.out.println("METHOD m11");
		return 5;
	}

	public long m12()
	{
		System.out.println("METHOD m12");
		return 5L;
	}

	public float m13()
	{
		System.out.println("METHOD m13");
		return 5F;
	}

	public double m14()
	{
		System.out.println("METHOD m14");
		return 5;
	}

	public char m15()
	{
		System.out.println("METHOD m15");
		return 'a';
	}

	public boolean m16()
	{
		System.out.println("METHOD m16");
		return true;
	}
	// Non primative type of method 

	public static String m18()
	{
		String st="Arbaj";
		System.out.println(st);
		return st;
	}  
	public static String m19()
	{
		System.out.println("Neta");
		return null;
	}
	public String m20()
	{
		String a="Alam";
		System.out.println(a);
		return a;
	}
	public String m21()
	{
		System.out.println("nothing");
		return null;
	}

	public static Return2 m22()
	{
		System.out.println("Hello");
		Return2 rt1=new Return2();
		return rt1;
	}
	public Return2 m23()
	{
		Return2 rt2=new Return2();
		return rt2;
	}

	

	public static void main (String[] args){
	 
	// access the static method
	m1();
	m2();
	m3();
	m4();	
	m5();	
	m6();
	m7();
	m8();

	// access the return statement

	System.out.println("*ACCESING THE RETURN VALUE");
	System.out.println(m1());
	System.out.println(m2());
	System.out.println(m3());
	System.out.println(m4());
	System.out.println(m5());
	System.out.println(m6());
	System.out.println(m7());
	System.out.println(m8()); 

	// by access the object 
	Return2 rt=new Return2();
	System.out.println(rt.m1());
	System.out.println(rt.m2());
	System.out.println(rt.m3());
	System.out.println(rt.m4());
	System.out.println(rt.m5());
	System.out.println(rt.m6());
	System.out.println(rt.m7());
	System.out.println(rt.m8());

	// by creating the variable 
	byte var1=m1();
	System.out.println(var1);
	short var2=m2();
	System.out.println(var2);
	int var3=m3();
	System.out.println(var3);
	long var4=m4();
	System.out.println(var4);
	float var5=m5();
	System.out.println(var5);
	double var6=m6();
	System.out.println(var6);
	char var7=m7();
	System.out.println(var7);
	boolean var8=m8();
	System.out.println(var8);
	

	// Access by the class name 
	
	System.out.println(Return2.m1());
	System.out.println(Return2.m2());
	System.out.println(Return2.m3());
	System.out.println(Return2.m4());
	System.out.println(Return2.m5());
	System.out.println(Return2.m6());
	System.out.println(Return2.m7());
	System.out.println(Return2.m8());

	// access the non static method 

	Return2 t = new Return2(); // create object to call non-static methods

	t.m9();
	t.m10();
	t.m11();
	t.m12();
	t.m13();
	t.m14();
	t.m15();
	t.m16();
	// calling non primative data type
	
	m18();
	m19();
	m22();
	t.m20();
	t.m21();
	t.m23();
	System.out.println("****ACCESING THE RETURN VALUE******");
	System.out.println(m18());
	System.out.println(m19());
	System.out.println(m22());
	// Access by the class name

	System.out.println(Return2.m18());
	System.out.println(Return2.m19());
	System.out.println(Return2.m22());
	
		
	
}
	

}