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
                queue.offer(b-a);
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
               
                queue.offer(b/a);
               }
                else queue.offer(Integer.valueOf(s));
            
        }
        return queue.poll();
    }
}
