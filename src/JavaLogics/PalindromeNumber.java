package JavaLogics;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int num = 123456789;
		int original = num;
		int rev = 0;
		
		while (num!=0) {
			int digit = num % 10;
			rev = rev*10 + digit;
			num = num / 10;
			
			if(original == rev) {
				System.out.println("Number is Palindrome"+ " " +rev);
			}else {
				System.out.println("Number is not palindrome"+ " " +rev);
			}
		}

	}

}
