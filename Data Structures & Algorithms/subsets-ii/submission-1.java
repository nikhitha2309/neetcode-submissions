class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        generate(nums,0,new ArrayList<>() , res);
        return res;
    }
     private void generate(int[] nums , int index ,
                          List<Integer> current ,
                          List<List<Integer>> res){
        if(index == nums.length){


            res.add(new ArrayList<>(current));
            return;
        }

        current.add(nums[index]);
        generate(nums,index+1, current,res);
        current.remove(current.size()-1);
        int j = index+1;

        while(j< nums.length && nums[j] == nums[index]){
            j+=1;
        }
        generate(nums,j,current,res);
    }
}
