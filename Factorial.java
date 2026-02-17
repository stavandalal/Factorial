package DSA;

public class Factorial {

    static int factorial(int n) {
        int res = 1;
        for (int i = 2; i <= n; i++)
            res = res * i;
            return res;
    }

    public static void main(String[] args) {
        int n = 6;
        System.out.println("The Factorial of "+n+" is " +factorial(6)+"");
    }
}
