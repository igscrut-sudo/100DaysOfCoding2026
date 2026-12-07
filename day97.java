public class day97{
    
    static int hitungFaktorial(int n) {
       
        if (n <= 1) {
            return 1;
        }
       
        return n * hitungFaktorial(n - 1);
    }

    public static void main(String[] args) {
        int hasil = hitungFaktorial(4);
        System.out.println("Faktorial dari 4 adalah: " + hasil);
    }
}
