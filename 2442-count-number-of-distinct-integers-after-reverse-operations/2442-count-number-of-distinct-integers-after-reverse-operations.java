class Solution {
    public int countDistinctIntegers(int[] a) {
        List<Integer> l = new ArrayList<>();
        for(int i=0;i<a.length;i++)
        {
            int rev = 0;
            int curr = a[i];
            while(curr > 0)
            {
                rev = rev*10 + (curr % 10);
                curr /= 10;
            }

            l.add(rev);
        }

        Set<Integer> set = new HashSet<>();

        for(int i=0;i<a.length;i++)
        {
            set.add(a[i]);
            set.add(l.get(i));
        }


        return set.size();
    }
}