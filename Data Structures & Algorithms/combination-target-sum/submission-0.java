class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        generate(nums,0,new ArrayList<Integer>() , 0, res,target);
        return res;
    }
    private  void generate(int[] nums , int index ,
                         ArrayList<Integer> current ,
                         int total,
                         List<List<Integer>> res,
                         int target){
        if(total == target){
            res.add(new ArrayList<>(current));
            return;
        }
        if(total > target || index == nums.length){
            return;
        }
        current.add(nums[index]);
        int sum = total+nums[index];
        generate(nums,index,current,sum,res,target);
        current.remove(current.size()-1);
        generate(nums,index+1,current,total,res,target);
    }
}
