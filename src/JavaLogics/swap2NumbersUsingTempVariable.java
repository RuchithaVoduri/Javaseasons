package JavaLogics;

public class swap2NumbersUsingTempVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10, b=20;
		System.out.println("Before Swapping");
		System.out.println(a);
		System.out.println(b);
		
		int temp=a;
		a=b;
		b=temp;
		
		System.out.println("After Swapping");
		System.out.println(a);
		System.out.println(b);

	}

}
