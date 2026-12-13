class Solution {

    public boolean isShipCapacityValid(int[] weights, int days,int mid) {
        int d = 1;
        int capacity = mid;
        for(int i=0;i<weights.length;i++){
            if(mid>=weights[i]){
                mid-= weights[i];
            }
            else{
                d++;
                mid = capacity;
                mid-= weights[i];
            }
        }

        return d<=days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int beg = 0;
        int end = 0;

        for(int i=0;i<weights.length;i++){
            beg = Math.max(weights[i],beg);
            end += weights[i];
        }

        int ans = 0;
        while(beg<=end){
            int mid = (beg + end)/2;
            if(isShipCapacityValid(weights,days,mid)){
                ans = mid;
                end  = mid -1;
            }   
            else{
                beg = mid+1;
            }
        }
        return ans;
    }
}