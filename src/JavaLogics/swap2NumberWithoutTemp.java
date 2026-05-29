package JavaLogics;

public class swap2NumberWithoutTemp {

	public static void main(String[] args) {
	// Approach 1
		
		int a=10, b=20;
		
		System.out.println("Before Swapping");
		System.out.println(a);
		System.out.println(b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After Swapping");
		System.out.println(a);
		System.out.println(b);
		
	// Approach 2
		
		int x=30, y = 40;
		System.out.println("Before Swapping");
		System.out.println(x);
		System.out.println(y);
		
		x= x^y;
		y= x^y;
		x= x^y;
		System.out.println("After Swapping");
		System.out.println(x);
		System.out.println(y);
		
				
	}

}
