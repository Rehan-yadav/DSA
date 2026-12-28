class Solution {
    public int findDiff(int[] arr) {
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0 ; i<n; i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int maxv=0;
        int minv=0;
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()>max){
                max=entry.getValue();
                maxv=entry.getKey();
            }
            
            if(entry.getValue()<min){
                min=entry.getValue();
                minv=entry.getKey();
            }
        }
        if(maxv!=minv){
            return max-min;
        }
        else return 0;
        
    }
}