class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int cnt1=0;
        int cnt2=0;
        int el1 = Integer.MIN_VALUE;
        int el2 = Integer.MIN_VALUE;
        for (int i=0;i<nums.length;i++){
            if(cnt1==0 && nums[i]!=el2){
                cnt1=1;
                el1=nums[i];
            }
            else if(cnt2==0 && nums[i]!=el1){
                cnt2=1;
                el2=nums[i];
            }else if (nums[i]==el1){
                cnt1++;
            }else if (nums[i]==el2){
                cnt2++;
            }else {
                cnt1--;
                cnt2--;
            }
        }
        int cnt3=0;
        int cnt4=0;
        for (int j=0;j<nums.length;j++){
            if (el1==nums[j]) cnt3++;
            if (el2==nums[j]) cnt4++;
        }int mini = (nums.length / 3) + 1;
        List<Integer> ls = new ArrayList<>();
        if (cnt3 >= mini) ls.add(el1);
        if (cnt4 >= mini) ls.add(el2);
        Collections.sort(ls);
        return ls;
    }
}