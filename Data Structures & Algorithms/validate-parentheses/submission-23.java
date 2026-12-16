class Solution {
    public boolean isValid(String s) {
        //anytime you see an open bracket push it onto stack, when you see a closed bracket pop off the stack
        //if once you traversed the string the stack is empty return true. 
        if(s.length() % 2 != 0) return false; 
        Stack<Character> st = new Stack<>(); 
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' 
            || s.charAt(i) == '['){
                st.push(s.charAt(i)); 
            } else if(!st.isEmpty() && isMatch(st.peek(), s.charAt(i))){
                st.pop(); 
            } else {
                return false; 
            }
        }
        return st.isEmpty(); 
    }
    public boolean isMatch(Character open, Character closed){
        if(open == '(' && closed == ')') return true; 
        if(open == '{' && closed == '}') return true; 
        if(open == '[' && closed == ']') return true; 
        return false; 
    }
}
