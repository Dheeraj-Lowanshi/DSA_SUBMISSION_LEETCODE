class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> digit=new ArrayList<>();
        int fact=1;
        for(int i=1; i<n; i++){
            fact=fact*i;
            digit.add(i);
        }
        digit.add(n);
        k=k-1;
        StringBuilder ans = new StringBuilder();
        while(true){
            int idx=k/fact;
            ans.append(digit.get(idx));
            digit.remove(idx);
            if(digit.size() == 0) break;

            k = k % fact;
            fact = fact/digit.size();
        }
        return ans.toString();
    }
}