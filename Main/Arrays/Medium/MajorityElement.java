package Arrays.Medium;

public class MajorityElement {
    static void main() {
        int[] nums={4,5,5};

        int prev=nums[0],count=0,n=nums.length,i=0,j=0;

        while(i<n && j<n){

            if(nums[i]==nums[j] && prev==nums[j]){
                    count++;
                    prev=nums[j];
                    j++;
            }else{
                count--;
                if(count==0){
                    i=j;
                    prev=nums[i];
                }else{
                    j++;
                }
            }
        }

        System.out.println(prev);

    }
}
