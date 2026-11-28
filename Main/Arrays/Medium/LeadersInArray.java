package Arrays.Medium;

import java.util.ArrayList;
import java.util.List;

public class LeadersInArray {
    static void main() {
    int[] nums = {1,2,5,3,1,2};

        List<Integer> result = new ArrayList<>();

        int i=0,j=i+1,n=nums.length;

        while(i<n && j<n){
            if(nums[i]>nums[j]){
                result.add(nums[i]);
            }
            i++;
            j++;

        }

        result.add(nums[n-1]);

        System.out.println(result);

    }
}
