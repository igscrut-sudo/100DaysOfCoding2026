package evaluasimentor;

public class day92 {

    public class ContohPembulatan {
    public static void main(String[] args) {
        double angka1 = 7.3;
        double angka2 = 7.8;
        double angkaNegatif = -7.3;

        // 1. Math.ceil()
        System.out.println("Ceil 7.3  : " + Math.ceil(angka1));       
        System.out.println("Ceil -7.3 : " + Math.ceil(angkaNegatif)); 

        // 2. Math.floor()
        System.out.println("Floor 7.8 : " + Math.floor(angka2));      
        System.out.println("Floor -7.3: " + Math.floor(angkaNegatif));

        // 3. Math.round()
        System.out.println("Round 7.3 : " + Math.round(angka1));     
        System.out.println("Round 7.8 : " + Math.round(angka2));      
    }
}
    
}
