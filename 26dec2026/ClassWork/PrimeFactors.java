package ClassWork;

public class PrimeFactors {
    public static void main(String[] args) {
        int number = 360;
        int n =number;

        System.out.print("Prime Factors of  "+ number  + ":[");

        for(int i=2; i<=n; i++){
            while(n%i==0){
                System.out.print(i + " ");
                n= n/i;
            }
            if(n==1){
                break;
            }
        }
        System.out.print("]");
    }
}
