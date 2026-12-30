class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        Map<String,Integer> map=new LinkedHashMap<>();
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(String i:map.keySet()){
            if(map.get(i)==1&&k==1){
                return i;
            }
            if(map.get(i)==1){
                k--;
            }
        }
        return "";
    }
}