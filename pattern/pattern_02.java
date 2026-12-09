package pattern;

public class pattern_02 {
    public static void main(String[] args) {
        // Print Right Angled triangle
        int n = 4;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
