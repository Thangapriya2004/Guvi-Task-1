package Task1;

public class Solution3 {
    // Write down the prgram to reverse the given number using loops.

    static void main() {
        String s = "876";

        isPalindrome(s);
    }



    public static boolean isPalindrome(String original){


        String reverse = "";
        for (int i = original.length()-1; i >=0; i--) {
            reverse=reverse+original.charAt(i);
        }
        System.out.println(reverse);

        return true;
    }


}



