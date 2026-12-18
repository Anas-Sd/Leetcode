class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        int n = nums.length;
        int m = queries.length;

        Map<Integer, Integer> map = new HashMap<>();
        int count = 1;

        for(int i=0;i<n;i++)
        {
            if(nums[i] == x)
            map.put(count++, i);
        }

        int index = 0;
        int ans[] = new int[m];

        for(int i : queries)
        {
            if(map.containsKey(i))
            ans[index++] = map.get(i);
            else
            ans[index++] = -1;
        }

        return ans;
    }
}