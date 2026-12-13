class Solution {

    public boolean canMakeBouquetsInDays(int[] bloomDay, int m, int k, int mid) {
        int flower = 0;
        int bouquet = 0;
        int p1 = 0;
        int p2 = 0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=mid){
                flower++;
                if(flower==k){
                    bouquet++;
                    flower=0;
                }
            }
            else{
                flower = 0;
            }
        }

        return bouquet>=m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
            int beg = 0;
            int end = -1;
            for(int i=0;i<bloomDay.length;i++){
                end = Math.max(end,bloomDay[i]);
            }

            int ans = -1;
            while(beg<=end){
                int mid = (beg + end)/2;

                if(canMakeBouquetsInDays(bloomDay,m,k,mid)){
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