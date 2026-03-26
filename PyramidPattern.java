public class PyramidPattern {
    public static void main(String[] args) {
        int n = 4;

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for(int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }

<<<<<<< HEAD
            System.out.println();
=======
            System.out.println(); 
>>>>>>> 9aa5e1cff0c4d1b8c671cdb7d2d9c6de53052ca1
        }
    }
}
