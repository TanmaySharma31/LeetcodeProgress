class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int maxC=1;
        for(int num:nums){
            if(!set.contains(num)){
                set.add(num);
            }
        }
        if(set.isEmpty()){
            return 0;
        }
        for(int num:set){
            int count=1;
            if(!set.contains(num-1)){
                while(set.contains(num+1)){
                    count++;
                    num++;

                }
                maxC=Math.max(maxC,count);
            }
        }
        return maxC;
        
    }
}