public class PrimeNumbers {
    public static void main(String[] args) {
        int count = 0;
        for(int num =10; num<=30; num++){
            boolean isPrime = true;

            for(int i=2; i<num; i++){
                if(num % i == 0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime){
                System.out.println(num );
                count ++;
            }
        }
        System.out.println("\nCount" + count);
    }
}
