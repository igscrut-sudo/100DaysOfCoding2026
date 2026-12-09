public class Day99 {
    static boolean jx(int n){
    if (n < 2) return false;
    for (int i = 2; i < n; i++){
        if (n % i == 0) return false;
    }
    return true;
}
public static void main(String[] args) {
    int n = 30;

    System.out.println("bilangan prima 1-" + n + ": ");
    for (int i = 0; i <= n; i++) {
        if (jx(i)) {
            System.out.print(i + " ");
        }   
    }
    System.out.println();
}
}
