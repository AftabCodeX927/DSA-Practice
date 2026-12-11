package pattern;

public class pattern_07 {
    public static void main(String[] args) {
        // Inverted Full Pyramid
        int n = 10;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i-1; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= 2*(n-i)+1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
