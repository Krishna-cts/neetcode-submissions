class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> pre=new HashMap<>();

        for(int[] p:prerequisites){
            int m=p[0];
            int d=p[1];
            pre.computeIfAbsent(m,k->new ArrayList<>()).add(d);
        }
int[] dependency=new int[1000];
        for(int i=0;i<numCourses;i++){
            
            if(dfs(i,pre,dependency)) continue;
            else return false;
            
        }
        return true;
        
    }
    boolean dfs(int i,Map<Integer,List<Integer>> pre,int[]  dependency){
        System.out.println(i);
        if(!pre.containsKey(i)) return true;
if(dependency[i]==1) return false;
        dependency[i]=1;
        for(int j:pre.get(i)){
            if(dfs(j,pre,dependency)) continue;
            else return false;
        }
        dependency[i]=0;
        pre.remove(i);
        return true;

    }
}
