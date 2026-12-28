class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        //have speed and dist, can calc time.
        //use a montonic stack, maintain a stack of all the different fleets
        //if an element takes longer than whats in our stack then add it as 
        //it will be new, otherwise dont. 
        int[] dist = new int[speed.length];
        double[] times = new double[speed.length];
        ArrayList<Pair> sor = new ArrayList<>();   
        for(int i = 0; i < speed.length; i++){
            dist[i] = target - position[i];
            times[i] = (double)dist[i] / speed[i];
            sor.add(new Pair(times[i], dist[i]));   
        }
        sor.sort((a, b) -> Integer.compare(a.d, b.d)); 
        Stack<Pair> st = new Stack<>(); 
        for(int i = 0; i < sor.size(); i++){
            if(!st.isEmpty() && st.peek().t < sor.get(i).t){
                st.push(sor.get(i)); 
            } else if(st.isEmpty()){
                st.push(sor.get(i)); 
            }
        }
        return st.size(); 
    }
    public class Pair{
        double t; 
        int d; 
        public Pair(double time, int dist){
            t = time; 
            d = dist; 
        }
    }
}
