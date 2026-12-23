import java.util.Arrays;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int num = 153;
        int original = num;
        int sum =0;
        int digits = String.valueOf(num).length();

        while(num >0){
            int digit = num % 10;
            sum = sum+(int)Math.pow(digit,digits);
            num = num/10;
        }
        if(sum == original){
            System.out.println(original + "->Special Match");
        }else{
            System.out.println(original + "->Regular");
        }
    }
}
