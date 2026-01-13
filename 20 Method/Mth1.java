class Mth1
{
	public static void m1(int [] i)
	{
		System.out.println("Arbaj");
		System.out.println(i);
		System.out.println(i.length);
		System.out.println(i[1]);
	}


	public static void m2(byte [] b)
	{
		System.out.println("Arbaj");
		System.out.println(b);
		System.out.println(b.length);
		System.out.println(b[1]);
	}
	public static void m4(short [] s)
	{
		System.out.println("Arbaj4");
		System.out.println(s);
		System.out.println(s.length);
		System.out.println(s[2]);
	}
	public static void m5(long [] l)
	{
		System.out.println("Arbaj5");
		System.out.println(l);
		System.out.println(l.length);
		System.out.println(l[1]);
	}
	public static void m6(float [] f)
	{
		System.out.println("Arbaj6");
		System.out.println(f);
		System.out.println(f.length);
		System.out.println(f[1]);
	}
   	public static void m8(double[] d)
        {
        	System.out.println("Method  double[]");
        	System.out.println(d);
        	System.out.println(d.length);
        	System.out.println(d[0]);
    	}
        public static void m7(char[] c)
        {
        	System.out.println("Method char[]");
        	System.out.println(c);
        	System.out.println(c.length);
        	System.out.println(c[0]);
    	}
    	public static void m9(boolean[] b)
    	{
        	System.out.println("Method  boolean[]");
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[0]);
	}
    	public static void m10(String[] s)
    	{
        	System.out.println("Method String[]");
        	System.out.println(s);
        	System.out.println(s.length);
        	System.out.println(s[0]);
    	}
	public static void m3(String [] a1,int [] i1)
	{
		System.out.println("Arabj2 Alam");
		System.out.println("Arbaj1");
		System.out.println(a1);
		System.out.println(a1.length);
		System.out.println(a1[1]);
		System.out.println(i1);
		System.out.println(i1.length);
		System.out.println(i1[1]);	
	
	}
   	public static void m11(int[] a, short[] b)
    	{
        	System.out.println("Method m10 - int[] & short[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[0]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[0]);
    	}
    	public static void m12(boolean[] a, byte[] b)
    	{
        	System.out.println("Method m18 - boolean[] & byte[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[1]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[2]);
    	}
	public static void m13(char[] a, String[] b)
    	{
        	System.out.println("Method  char[] & String[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[2]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[0]);
    	}
    	public static void m14(String[] a, boolean[] b)
    	{
        	System.out.println("Method  String[] & boolean[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[0]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[0]);
    	}
	public static void m15(byte[] a, char[] b)
    	{
        	System.out.println("Method  byte[] & char[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[1]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[1]);
    	}
	public static void m16(long[] a, double[] b)
    	{
        	System.out.println("Method  long[] & double[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[2]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[2]);
    	}
    	public static void m17(short[] a, long[] b)
    	{
        	System.out.println("Method  short[] & long[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[0]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[1]);
    	}
    	public static void m18(double[] a, float[] b)
    	{
        	System.out.println("Method  double[] & float[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[1]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[0]);
    	}
    	public static void m19(float[] a, boolean[] b)
    	{
        	System.out.println("Method  float[] & boolean[]");
        	System.out.println(a);
        	System.out.println(a.length);
        	System.out.println(a[0]);
        	System.out.println(b);
        	System.out.println(b.length);
        	System.out.println(b[1]);
    	}
	public static void main(String [] args)
	{
		int [] a={1,2,3,4};
		m1(a);
		String [] s1={"Shiv","Anmol"};
		int [] i1={1,3,45,3423};
		m3(s1,i1);
		byte [] b1={1,21,33,29};
		m2(b1);
		short [] s2={21,233,45,55};
		m4(s2);
		long [] l1={15445,123654,555255,122364};
		m5(l1);
		float [] f1={2.2f,2.03f,2.32f};
		m6(f1);
		double [] d1={22.21,221.10,21.0};
		m8(d1);
		char [] c1={'A','B','S','W'};
		m7(c1);
		boolean [] b2={true,false,true,true};
		m9(b2);
		String [] s3={"Arbaj","Alam","Shiv","Vikash"};
		m10(s3);
	        int[] a11 = {10,20,30};
        	short[] b11 = {5,6,7};
        	m11(a11,b11);
        	boolean[] a12 = {false,true,false};
        	byte[] b12 = {4,5,6};
        	m12(a12,b12);
		char[] a13 = {'P','Q','R'};
        	String[] b13 = {"Hello","World"};
        	m13(a13,b13);
	        String[] a14 = {"Yes","No"};
        	boolean[] b14 = {true,false};
        	m14(a14,b14);
		byte[] a15 = {1,2,3};
        	char[] b15 = {'X','Y','Z'};
        	m15(a15,b15);
		long[] a16 = {111L,222L,333L};
        	double[] b16 = {1.1,2.2,3.3};
        	m16(a16,b16);
		short[] a17 = {11,22,33};
        	long[] b17 = {100L,200L,300L};
        	m17(a17,b17);
		double[] d11 = {2.2,3.3,4.4};
        	float[] f11 = {1.1f,2.2f};
        	m18(d11,f11);
	        float[] a19 = {9.9f,8.8f,7.7f};
        	boolean[] b19 = {true,false};
        	m19(a19,b19);

	}
	
}