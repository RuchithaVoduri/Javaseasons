package JavaLogics;

public class largesstOf3Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=949, b=1713, c=399;
		
		if(a>=b && a>=c) {
			System.out.println("a is Largest"+ ":" +a);
		}else 
			if(b>=a && b>=c) {
				System.out.println("b is Largest" + ":" +b);
			}
			else {
				System.out.println("c is Largest"+ ":" +c);
			}

	}

}
