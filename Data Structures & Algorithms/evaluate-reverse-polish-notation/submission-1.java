class Solution {
    public int evalRPN(String[] tokens) {
        ArrayDeque<Integer> queue=new ArrayDeque<>();

        for(String s: tokens){

            if(s.equals("+"))
               {
                int a=queue.pollLast();
                int b=queue.pollLast();
                queue.offer(a+b);
               }
            else if(s.equals("-")){
                int a=queue.pollLast();
                int b=queue.pollLast();
                queue.offer(a-b);
            }
                
            else if(s.equals("*"))
                {int a=queue.pollLast();
                int b=queue.pollLast();
                queue.offer(a*b);
                }
            else if(s.equals("/"))
               {
                int a=queue.pollLast();
                int b=queue.pollLast();
                b=b==0?1:b;
                queue.offer(a/b);
               }
                else queue.offer(Integer.valueOf(s));
            
        }
        return queue.poll();
    }
}
