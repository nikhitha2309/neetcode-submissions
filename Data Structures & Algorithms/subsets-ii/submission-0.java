class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>> res = new HashSet<>();
        generate(nums,0,new ArrayList<>() , res);
        return res.stream().toList();
        
    }
     private void generate(int[] nums , int index ,
                          List<Integer> current ,
                          Set<List<Integer>> res){
        if(index == nums.length){

            List<Integer> temp = (new ArrayList<>(current));
            Collections.sort(temp);
            res.add(temp);
            return;
        }

        current.add(nums[index]);
        generate(nums,index+1, current,res);
        current.remove(current.size()-1);
        generate(nums,index+1,current,res);
    }
}
