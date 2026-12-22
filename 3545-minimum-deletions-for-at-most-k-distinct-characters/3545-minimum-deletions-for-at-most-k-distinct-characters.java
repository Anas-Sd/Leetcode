class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();

        Map<Character, Integer> map = new HashMap<>();
        List<Integer> l = new ArrayList<>();

        for(int i=0;i<n;i++)
        {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for(char i : map.keySet())
        l.add(map.get(i));

        Collections.sort(l);

        int minDeletions = 0, index = 0;
        int diff = map.size() - k;

        if(diff <= 0)
        return 0;
        else
        {
            while(diff-- > 0)
            minDeletions += l.get(index++);

            return minDeletions;
        }
    }
}