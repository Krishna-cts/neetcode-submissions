class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
       if(hand.length%groupSize!=0) return false;
Map<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<hand.length;i++){

        map.put(hand[i],map.getOrDefault(hand[i],0)+1);

       } 
int prevHigh=Integer.MIN_VALUE;
int group=groupSize;
       for(int i=0;i<=1000;i++){
//System.out.println(i+" "+prevHigh);
if(!map.containsKey(i)||map.get(i)==0) continue;

if(prevHigh==Integer.MIN_VALUE||i-prevHigh==1){
group--;
prevHigh=i;
map.put(i,map.get(i)-1);
if(map.get(i)<0)
map.remove(i);
}
else{
    System.out.println(i);
    return false;
}
if(group==0){
    i=0;
    group=groupSize;
    prevHigh=Integer.MIN_VALUE;
}
       }
    return true;
    }
}

/**
1-1
2-2
3-2
4-2
5-1

**/
