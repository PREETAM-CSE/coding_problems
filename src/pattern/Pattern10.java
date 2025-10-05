package pattern;

public class Pattern10 {
    /*
        12344321
        123**321
        12****21
        1******1


     */
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
                for(int j=1;j<=n-i+1;j++){
                    System.out.print(j);
                }
                for(int k=1;k<=2*(i-1);k++){
                    System.out.print("*");
                }
                for(int j=n-i+1;j>0;j--){
                    System.out.print(j);
                }
            System.out.println();
        }
    }
}
