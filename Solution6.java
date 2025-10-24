package Task1;

public class Solution6 {

    // Write a java program to print bellowed pattern ->i and j and k=>5
    static void main() {
        int n=5;
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                if(j<=i)
                    System.out.print((n-j+1)+" ");
                else
                    System.out.print((n-i+1)+" ");
            }
            System.out.println();
        }
    }
}
