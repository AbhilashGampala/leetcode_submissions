class Solution {
    int[] stack;
    int top=-1;
    void push(int x){
        if (top==stack.length-1) return ;
        stack[++top]=x;
    } 
    int pop(){
        if(top==-1) return -1;
        return stack[top--];
    }
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        stack=new int[n];
        int nge[]=new int[n];
        for(int i=2*n-1;i>0;i--){
            int ind=i%n;
            while(top!=-1&&stack[top]<=nums[ind])
                pop();
            if(top==-1)
                nge[ind]=-1;
            else
                nge[ind]=stack[top];
            push(nums[ind]);
        }
        return nge;
    }
}