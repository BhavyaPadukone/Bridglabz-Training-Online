package ClassWork;

public class EquilibriumIndex {
    public static void main(String[] args) {
        int [] arr = {1,7,3,6,5,6};
        int sum =0;
        for(int i=0; i< arr.length; i++){
            sum += arr[i];
        }
        int leftSum=0, rightSum=0;
        int pos=0;
        for(int i=0; i< arr.length; i++){
            rightSum= sum -leftSum - arr[i];
            if(leftSum==rightSum){
                pos=i;
                break;
            }
            leftSum+= arr[i];
        }
        if(pos==0){
            System.out.println("No Balance Point");
        }
        else{
            System.out.println("Balance Point: Slot "+ pos+1+ " (Weight: "+ arr[pos]+")" );
        }
    }
}
