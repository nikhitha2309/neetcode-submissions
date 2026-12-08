class Solution {
    public List<List<Integer>> permute(int[] nums) {
         List<List<Integer>> permutations = new ArrayList<>();
        getPermutations(nums,new ArrayList<>(),new HashSet<>(),permutations);
        return permutations;
        
    }

    public void getPermutations(int[] nums ,  List<Integer> current , Set<Integer> track, List<List<Integer>> permutations){
        if(current.size() == nums.length){
            permutations.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!track.contains(i)){
                current.add(nums[i]);
                track.add(i);
                getPermutations(nums,current,track,permutations);
                current.remove(current.size() -1 );
                track.remove(i);
            }

        }
    }
}
