import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1,1,1,1,2,2,3,3,3,3};
        ArrayList<Integer> newNums = new ArrayList<Integer>();

        for(int i = 0; i < nums.length; i++){
            for(int j = i + 1; j < nums.length; j++){
                if (nums[i] == nums[j]) {
                    nums[j] = 0;
                }
            }
        }

        for(int num: nums){
            if(num != 0){
                newNums.add(num);
            }
        }
        System.out.println("Array w/o duplicates");
        for(Integer num: newNums){
            System.out.println(num);
        }

    }
}