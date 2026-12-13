class Solution {

    public int findTimeForSpeed(int[] piles,int speed) {
        int time = 0;
        for(int i=0;i<piles.length;i++){
            time += Math.ceil((double)piles[i]/speed);
        }

        return time;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int beg = 0;
        int end = -1;
        int ans = 0;
        for(int i=0;i<piles.length;i++){
            end = Math.max(end,piles[i]);
        }

        while(beg<=end){
            int mid = (beg + end)/2;
            if(findTimeForSpeed(piles,mid)<=h){
                ans = mid;
                end = mid - 1;
            }
            else{
                beg = mid + 1;
            }
        }

        return ans;
    }
}