class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int low=1;

        int high=0;
        for(int i:piles){
            high=i>high?i:high;
        }
        while(low<high){

            int mid=low+(high-low)/2;

            if(canFinish(piles,mid,h)){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return high;
    }

    boolean canFinish(int[] piles ,int k,int h){
        int total=0;
int hours=0;
        for(int i:piles){
i=i-k;
hours++;
while(i>0){
    i=i-k;
hours++;
}
if(hours>h) return false;
        }
        return true;
    }
}
