package pattern;

public class pattern_01 {
    public static void main(String[] args) {
        // Print solid rectangle
        int n = 6;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j<=n; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
