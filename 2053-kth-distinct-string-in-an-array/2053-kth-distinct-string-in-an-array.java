class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new LinkedHashMap<>();
        for(String x:arr){
            map.put(x, map.getOrDefault(x,0)+1);
        }
        List<String> l = new ArrayList<>();
        for(String x:map.keySet()){
            if(map.get(x)==1) l.add(x);
        }
        if(k<=l.size()) return l.get(k-1);
        return "";
    }
}