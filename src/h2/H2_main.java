package h2;

public class H2_main {
	static int [] a = new int [1000];

	public static void main(String[] args) {
		int a = 40;
		benchmark(a);

	}
	public static int rekursiv(int n) {
		if (n==1 || n == 2) {return 1;};
		return rekursiv (n-1) + rekursiv (n-2);
	}
	
	
	public static int fibonacciCached (int n) {
		if (n==1 || n ==2) {
			a[n] = 1;
			return 1;};
		if (a[n] != 0)
			return a[n];
		a[n] = fibonacciCached (n-1) + fibonacciCached(n-2);
		return a [n];
	}

	public static int iterativ (int n) {
		if (n == 1) {return 1;};
		if (n ==2 ) {return 1; };
		int zahl1 = 1;
		int zahl2 = 1;
		int ergebnis = 0;
		for (int i =3; i <= n; i++) {
			ergebnis = zahl1 + zahl2;
			zahl1 = zahl2;	
			zahl2 = ergebnis;	
		}
		return zahl2;
}
	public static void benchmark(int n) {
		long start1 = System.nanoTime();
		int r1= rekursiv(n);
		long end1 = System.nanoTime();
		System.out.println("Elapsed nanoseconds (rekursiv) : "+ (end1- start1));
		System.out.println("Ergebnis:" + r1);
		
		long start2 = System.nanoTime();
		int r2 =fibonacciCached(n);
		long end2 = System.nanoTime();
		System.out.println("Elapsed nanoseconds (fibonacciCached) : "+ (end2 -start2));
		System.out.println("Ergebnis:" + r2);
		
		long start3 = System.nanoTime();
		int  r3= iterativ(n);
		long end3 = System.nanoTime();
		System.out.println("Elapsed nanoseconds (iterativ) : "+ (end3-start3));
		System.out.println("Ergebnis:" + r3);
			
		
	}
}
