public class AkunBankTest {
    public static void main(String[] args) {
        AkunBank akunBank1= new AkunBank (0);
        // AkunBank akunBank2= new AkunBank (0);
        // AkunBank akunBank3= new AkunBank (0);
        akunBank1.setSaldo (20);
        System.out.println("saldo akunBank1: "+akunBank1.getSaldo());
        //  akunBank2.setSaldo (40);
        // System.out.println("saldo akunBank2: "+akunBank2.getSaldo());
        //  akunBank3.setSaldo (80);
        // System.out.println("saldo akunBank3: "+akunBank3.getSaldo());

        akunBank1.menabung(-20);
        
    
    }


    
}
