import java.util.Scanner;
public class PalindromeCheck
 {
    public static boolean isPalindrome(String str) 
	{
        int n = str.length();
        for (int i = 0; i < n / 2; i++)
		{
            if (str.charAt(i) != str.charAt(n - 1 - i)) return false;
        }
        return true;
    }
    public static void main(String[] args)
	{
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        boolean custom = isPalindrome(text);
        boolean builtIn = text.equals(new StringBuilder(text).reverse().toString());
        System.out.println(custom);
        System.out.println(builtIn);
    }
}


