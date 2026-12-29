class Solution {
    public List<List<String>> displayTable(List<List<String>> orders) 
    {
        int n = orders.size();
        List<List<String>> l = new LinkedList<>();

        Map<String, Map<String, Integer>> map = new TreeMap<>((x, y) -> Integer.compare(Integer.parseInt(x), Integer.parseInt(y)));


        for(List<String> i : orders)
        {
            String tableNo = i.get(1);
            String foodItem = i.get(2);

            if(!map.containsKey(tableNo))
            map.put(tableNo, new HashMap<>());

            Map<String, Integer> innerMap = map.get(tableNo);
            innerMap.put(foodItem, innerMap.getOrDefault(foodItem, 0) + 1);
        }

        for(int i=0;i<=map.size();i++)
        l.add(new ArrayList<>());

        for(List<String> i : orders)
        {
            if(!l.get(0).contains(i.get(2)))
            l.get(0).add(i.get(2));
        }

        Collections.sort(l.get(0));
        l.get(0).addFirst("Table");

        int index = 1;


        for(String j : map.keySet())
        {
            Map<String, Integer> innerMap = map.get(j);
            for(int i=0;i<l.get(0).size();i++)
            {
                if(i == 0)
                l.get(index).add(j);
                else
                {
                    String item = l.get(0).get(i);
                    if(!innerMap.containsKey(item))
                    l.get(index).add("0");
                    else
                    {
                        int itemCount = innerMap.get(item);                        
                        l.get(index).add(String.valueOf(itemCount));
                    }
                }
            }
            index++;
        }

        return l;
    }
}

class Pair
{

}