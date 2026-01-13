class P2
{
	public static void m1()
	{
		System.out.println("Arbaj");
		m3();

	}

	public static void m2()
	{
		System.out.println("Alam");
		m3();

	}
	public static void m3()
	{
		System.out.println("ARBAJ Alam ");
		m1();

	}
	public static void main(String [] args)

	{
		System.out.println("Start");
		m2();
	}
}