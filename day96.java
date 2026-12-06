package evaluasimentor;
import java.util.Scanner; // 1. Import Scanner

public class day96{

    
    public static double hitungLuasPersegi(double sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
     
        Scanner input = new Scanner(System.in);

    
        System.out.print("Masukkan panjang sisi persegi: ");
        double s = input.nextDouble();

    
        double luas = hitungLuasPersegi(s);

      
        System.out.println("Luas persegi adalah: " + luas);

     
}

}
