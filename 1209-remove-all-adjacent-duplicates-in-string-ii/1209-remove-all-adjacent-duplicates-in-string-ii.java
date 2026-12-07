class Solution {
//o(n) space O(n)
    class Pair{
        char ch;
        int count;

        Pair(char ch ,int count){
            this.ch = ch;
            this.count = count;
        }

    }
    public String removeDuplicates(String s, int k) {
        Stack<Pair>st = new Stack<>();
        StringBuilder ans = new StringBuilder();

         for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);

            if(!st.isEmpty() && st.peek().ch == ch){
                st.peek().count++;

                if(!st.isEmpty() && st.peek().count == k){
                     st.pop();
                }
            }
            
            else{
                st.push(new Pair(ch,1));
            }
         }
//Final stack traverse karke har pair ka character uski frequency jitni baar append karna hoga.
         while(!st.isEmpty()){
            Pair p = st.pop();

            for(int i = 0;i<p.count;i++){
                ans.append(p.ch);
            }
         }

        
    return ans.reverse().toString();     
    }
}