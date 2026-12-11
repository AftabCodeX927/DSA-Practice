package pattern;

public class pattern_06 {
    public static void main(String[] args) {
        // Full Pyramid (Equilateral Triangle)
         int n = 10;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= 2*i-1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
