package pattern;

public class pattern_05 {
    public static void main(String[] args) {
        // Inverted Mirrored Right-Angled Triangle
        int n = 4;
        for(int i = 1; i <= 4; i++){
            for(int j = 1; j <= i-1; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= n-i+1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
