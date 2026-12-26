package ClassWork;

public class BankDeposit {
    public static void main(String[] args) {
        int [] deposit = {500, 0, 1200, 99999, 300};

        int total =0;

        for(int i=0; i<deposit.length; i++){
            if(deposit[i]==0){
                System.out.println("Skipped cancled slip");
                continue;
            } else if (deposit[i]==99999) {
                System.out.println("Emergency freeze triggered");
                break;
            }
            total = total+deposit[i];
        }
        System.out.println("Audited Valid Total: Rs "+ total);
    }
}
