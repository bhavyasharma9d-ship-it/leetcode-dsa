class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int map[]=new int[1000001];
        for(int i=0;i<nums.length;i++){
            map[nums[i]]=i;
        }

        for(int i=0;i<operations.length;i++){
            int ind=map[operations[i][0]];
            nums[ind]=operations[i][1];
            map[operations[i][1]]=ind;
        }

        return nums;
    }
}