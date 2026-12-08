class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> combinations = new ArrayList<>();
        generate(candidates,0,0,new ArrayList<>(),target , combinations);
        return combinations;
        
    }
    public void generate(int[] candidates ,int index, int total, List<Integer> current, int target,List<List<Integer>> combinations){

        
        if(index > candidates.length){
            return;
        }


        if(total == target){

            combinations.add(new ArrayList<>(current));
            return;
        } else if (total  >target) {
            return;
        }
        if(index <= candidates.length-1){
            int sum = total+candidates[index];
            current.add(candidates[index]);
            generate(candidates,index+1,sum,current,target,combinations);
            int i =1 ;
            current.remove(current.size()-1);
            while(index+i<candidates.length && candidates[index] == candidates[index+i]){
                i++;
            }
            if(index+i <candidates.length) {
                generate(candidates, index + i, total, current, target, combinations);
            }
            return;
        }

    }
}
