class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> permutations = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        getPermutations(nums,new ArrayList<>(),visited,permutations);
        return permutations;
        
    }

    public void getPermutations(int[] nums ,  List<Integer> current , boolean[] visited, List<List<Integer>> permutations){
        if(current.size() == nums.length){
            permutations.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]){
                current.add(nums[i]);
                visited[i] = true;
                getPermutations(nums,current,visited,permutations);
                current.remove(current.size() -1 );
                visited[i] = false;
            }

        }
    }
}
