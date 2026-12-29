class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int currentStep=cost[1],prevStep=cost[0];

        for(int i=2;i<cost.length;i++){
            int costi=Math.min(currentStep,prevStep)+cost[i];
            prevStep=currentStep;
            currentStep=costi;

        }
        return Math.min(currentStep,prevStep);
    }
}
