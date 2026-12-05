class ThreeConsecutiveOdds{
    public boolean threeConsecutiveOdds(int[] arr) {
        int n=arr.length-2;
        for(int i=0;i<n;i++){
            if(arr[i]%2!=0&&arr[i+1]%2!=0&&arr[i+2]%2!=0){
                return true;
            }
        }
        return false;
    }
}
	