package Arrays.LogicBuilding;

import java.util.ArrayList;
import java.util.List;

public class UnionOfTwoSortedArrays {
    static void main() {
        int[] arr1 = {3,4,6,7,9,9};
        int[] arr2 = {1,5,7,8,8};

        System.out.println(unionOfTwoSortedArrays(arr1,arr2));
    }

    static List<Integer> unionOfTwoSortedArrays(int[] nums1,int[] nums2) {

        int i=0,j=0;
        int n1=nums1.length;
        int n2=nums2.length;
        int prev = -1;
        List<Integer> ans = new ArrayList<>();
        while(i<n1 && j <n2){

            if(nums1[i]<=nums2[j] && nums1[i] != prev ){
                ans.add(nums1[i]);
                prev=nums1[i];
                i++;
            }else if(nums1[i]>nums2[j]  && nums2[j] != prev){
                ans.add(nums2[j]);
                prev=nums2[j];
                j++;
            }else{
                j++;
            }
        }


        while(i<n1){
            if(nums1[i]!=prev){
                ans.add(nums1[i]);
                prev=nums1[i];
            }
            i++;

        }

        while(j<n2){

        if(nums2[j]!=prev){
            ans.add(nums2[j]);
            prev=nums2[j];
        }

            j++;

        }

        return ans;
    }
}
