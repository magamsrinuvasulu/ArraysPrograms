class Jump{
    public int jump(int[] nums) {
        int jump=0,first=0,end=0;
        for(int i=0;i<nums.length-1;i++){
            first=Math.max(first,i+nums[i]);
            if(i==end){
                jump++;
                end=first;
            }
        }
        return jump;
    }
}