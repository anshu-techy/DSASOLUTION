import java.util.*;

public class three {

    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i < nums.length - 2; i++) {

            for(int j = i + 1; j < nums.length - 1; j++) {

                for(int k = j + 1; k < nums.length; k++) {

                    if(nums[i] + nums[j] + nums[k] == 0) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    }

                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {-1,0,1,2,4};

        List<List<Integer>> ans = threeSum(nums);

        System.out.println(ans);
    }
}