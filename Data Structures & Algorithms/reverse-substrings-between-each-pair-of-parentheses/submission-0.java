class Solution {
    public String reverseParentheses(String s) {
        //we are going to use a queue and a stack. 
        //keep pushing letters onto a stack, when you get to a closed bracket
        //push the letters onto a queue until you get to prev open bracket. 
        //then get rid of prev open bracket and push characters from queue back onto stack
        StringBuilder sb = new StringBuilder(""); 
        int l = 0; 
        int r = s.length()-1; 
        Stack<Character> st = new Stack<>(); 
        Queue<Character> q = new ArrayDeque<>();
        while(l <= r){
            if(s.charAt(l) == ')'){
                while(!st.isEmpty() && st.peek() != '('){
                    q.offer(st.pop()); 
                }
                if(!st.isEmpty() && st.peek() == '(') st.pop(); 
                while(!q.isEmpty()){
                    st.push(q.poll()); 
                }
                l++; 
            } else {
                st.push(s.charAt(l)); 
                l++; 
            }
        }
        for(char ch : st){
            sb.append(ch); 
        }
        return sb.toString(); 
    }
}
