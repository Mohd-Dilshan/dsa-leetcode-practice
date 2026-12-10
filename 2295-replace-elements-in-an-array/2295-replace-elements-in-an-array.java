class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap <Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i<nums.length;  i++) {
            mp.put(nums[i], i);
        }
        for(int i = 0; i<operations.length; i++) {
            int a = operations[i][0];
            int b = operations[i][1];

            if(mp.containsKey(a) && !mp.containsKey(b)) {
                int index = mp.get(a);
                mp.remove(a);
                mp.put(b,index);
            }
        }
        int [] ans  = new int[nums.length];
        for(Map.Entry<Integer, Integer> x : mp.entrySet()) {
            int val = x.getKey();
            int index = x.getValue();
            ans[index] = val;
        }
        return ans;
    }
}