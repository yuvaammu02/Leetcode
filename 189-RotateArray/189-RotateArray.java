// Last updated: 12/12/2026, 13:49:57
1class Solution {
2    public void rotate(int[] nums, int k) {
3          int n = nums.length;
4           k = k%n;
5           reverse(nums,0,n-1);
6           reverse(nums,0,k-1);
7           reverse(nums,k,n-1);
8        }
9        static void reverse(int[] nums,int i,int j){
10            while(i <j){
11                int temp = nums[i];
12                nums[i] =  nums[j];
13                nums[j] = temp;
14                i++;
15                j--;
16            }
17        }
18    }