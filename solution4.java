package Task1;

public class solution4 {
    // Write a java program to Find the smallest number among three numbers.
static double snum = 0;

    public static void main(String[] args){
        double x = 10;
        double y = 20;
        double z = 30;
        double d = SmallNum(x,y,z);
        System.out.println("Smallest Number :-"+d);
    }
static double SmallNum(double a, double b, double c) {
        if (a>b){
            if (b>c){
                snum = c;
            }
            else {
                snum = b;
                }
            }
        else {
            if (a<c){
                snum = a;
            }
            else {
                snum = c;
            }
            return snum;
        }


    return a;
}
}