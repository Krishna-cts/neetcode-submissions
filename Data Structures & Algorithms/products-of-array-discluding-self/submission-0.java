class Solution {
    public int[] productExceptSelf(int[] nums) {

int ftob[]=new int[nums.length];
int btof[]=new int[nums.length];
ftob[0]=1;
btof[nums.length-1]=1;

for(int i=1;i<nums.length;i++){
int j=nums.length-1-i;
    ftob[i]=ftob[i-1] * nums[i-1];
    btof[j]=btof[j+1] * nums[j+1];
}
for(int i=0;i<nums.length;i++)
ftob[i]*=btof[i];

return ftob;

    }
}  
