class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> list) {
        int n=list.size();
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            if(!map.containsKey(list.get(i)))
            {
                map.put(list.get(i), map.getOrDefault(list.get(i), 0)+1);
            }
            else
            {
                // map.put(list.get(i), map.getOrDefault(list.get(i), 0 )-1);
                map.remove(list.get(i));
            }
        }
        List<Integer> l = new ArrayList<>();
        for(int i: map.keySet())
        {
            l.add(i);
        }

        Collections.sort(l);


            return l;


        
    }
}