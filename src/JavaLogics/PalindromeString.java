package JavaLogics;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Ruchitha";
		String reverse = "";
		
		for(int i=str.length()-1; i>=0; i--) {
			reverse += str.charAt(i);
			if(str.equals(reverse)) {
				System.out.println("String is Palindrome" + " " +reverse);
			}else {
				System.out.println("String is not a Palindrome" + " " + reverse);
			}
		}

	}

}
