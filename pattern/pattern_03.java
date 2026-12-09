package pattern;

public class pattern_03 {
    public static void main(String[] args) {
        // print Inverted Right-Angled Triangle
        int n = 4;
        for(int i = n; i >= 1; i--){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
