class Solution {
    public int secondHighest(String s) {
        int index=0;
        List<Integer> nums=new ArrayList<>();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                 nums.add(c-'0');
            }
        }
        if(nums.size()<2){
            return -1;
        }
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;

        for(int i=0;i<nums.size();i++){
            if(nums.get(i)>max){
                secondMax=max;
                max=nums.get(i);
                
            }
           else if(nums.get(i)>secondMax && nums.get(i)!=max){
                secondMax=nums.get(i);
            }
        }
        return secondMax==Integer.MIN_VALUE?-1:secondMax;
    }
}