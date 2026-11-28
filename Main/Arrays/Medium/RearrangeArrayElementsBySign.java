package Arrays.Medium;

import java.util.Arrays;

public class RearrangeArrayElementsBySign {
    static void main() {
        int[] nums = {2,4,5,-1,-3,-4};
        int n = nums.length;
        int[] result = new int[n];
        int k=0,j=0;

        for(int i=0;i<n;i++){
            if(nums[i]>=0){
                result[k+k]=nums[i];
                k++;
            }else{
                result[j+j+1]=nums[i];
                j++;

            }
        }

        System.out.println(Arrays.toString(result));
    }
}
