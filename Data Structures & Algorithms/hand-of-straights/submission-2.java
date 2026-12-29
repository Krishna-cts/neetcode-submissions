class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
       if(hand.length%groupSize!=0) return false;
TreeMap<Integer,Integer> map=new TreeMap<>();
       for(int i=0;i<hand.length;i++){

        map.put(hand[i],map.getOrDefault(hand[i],0)+1);

       } 


while(!map.isEmpty()){

    int key=map.firstKey();

    for(int i=0;i<groupSize;i++){
        int card=key+i;
        if(!map.containsKey(card)) return false;

        int val=map.get(card);

        if(val==1)
        map.remove(card);
        else
        map.put(card,val-1);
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
