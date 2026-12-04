class Solution {
    private void swap(int[] nums, int i, int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }

    private void generate(int index, int[] nums, List<List<Integer>> ans){
        if(index==nums.length){
            List<Integer> curr = new ArrayList<>();
            for(int num:nums){
                curr.add(num);
            }
            ans.add(curr);
            return;
        }

        for(int i=index; i<nums.length; i++){
            swap(nums, index, i);

            generate(index+1, nums, ans);

            swap(nums, index, i);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        generate(0, nums, ans);
        return ans;
    }
}