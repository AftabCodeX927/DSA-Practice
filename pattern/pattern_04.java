package pattern;

public class pattern_04 {
    public static void main(String[] args) {
        // Mirrored Right-Angled Triangle
        int n = 4;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= i; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
