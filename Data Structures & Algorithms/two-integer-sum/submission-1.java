class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if(!map.containsKey(nums[i])){

                List<Integer> list = new ArrayList<>();
                list.add(i);
                map.put(nums[i], list);
            }else{
                List<Integer> list = map.get(nums[i]);
                list.add(i);
                map.put(nums[i], list);
            }
        }


        for (int i = 0; i < nums.length; i++) {

            int temp = target - nums[i];
            if(map.containsKey(temp)){
                List<Integer> index_list = map.get(temp);
                for (Integer ind : index_list) {
                    if(ind != i){
                        return new int[]{i, ind};
                    }
                }
            }

        }
        return  null;
    }
}
