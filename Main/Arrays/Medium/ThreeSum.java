package Arrays.Medium;

import java.util.*;

public class ThreeSum {
    static void main() {
        int[] nums = {-1,0,1,2,-1,-4};

        int n = nums.length;
        Set<List<Integer>> result = new HashSet<>();


        for(int i =0;i<n;i++){
            Set<Integer> track = new HashSet<>();

            for(int j = i+1;j<n;j++){
                int sum = -(nums[i]+nums[j]);
                if(track.contains(sum)){
                    List<Integer> values = new ArrayList<>(List.of(nums[i],nums[j],sum));
                    Collections.sort(values);
                    result.add(values);
                }
                track.add(nums[j]);
            }
        }

        System.out.println(result);
    }
}
