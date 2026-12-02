package Arrays.Medium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInArray {
    static void main() {
    int[] nums = {-3,4,5,1,-4,-5};
    int n = nums.length;

        List<Integer> result = new ArrayList<>();
        result.add(nums[n-1]);
        int prevMax = nums[n-1];

        for(int i=n-2;i>=0;i--){
            if(nums[i]>prevMax){
                result.add(nums[i]);
                prevMax=nums[i];
            }
        }

        Collections.reverse(result);

        System.out.println(result);

    }
}
