package pattern;

public class pattern_10 {
    public static void main(String[] args) {
        // Butterfly pattern
        int n = 5;
        // upper half
        for(int i = 1; i <= n; i++){
            // left star
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            // beech ka spaces
            for(int j = 1; j <= 2 * (n-i); j++){
                System.out.print("  ");
            }
            // Right star
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        // down half
        for(int i = n; i >= 1; i--){
            // left star
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            // beech ka spaces
            for(int j = 1; j <= 2 * (n-i); j++){
                System.out.print("  ");
            }
            // Right star
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}