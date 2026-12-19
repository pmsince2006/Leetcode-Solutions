import java.util.*;
class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    public void generate(int[] nums, int i, ArrayList<Integer> curr, boolean[] used){
        if(i == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int j = 0; j < nums.length; j++){
            if(used[j] == false){
                used[j] = true;
                curr.add(nums[j]);

                generate(nums,i + 1, curr,used);
                curr.remove(curr.size() - 1);
                used[j] = false;
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        ans.clear();
        boolean[] used = new boolean[nums.length];
        generate(nums,0,new ArrayList<>(),used);
        return ans;
    }
}