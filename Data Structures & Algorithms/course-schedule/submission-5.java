class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //take pre req and form an adjList. Where we have a node and 
        //all of its neigbors in a hashmap. its fine if all paths 
        //always lead to a class tht has no prereq, but errors if a path 
        //goes back on itself and hence a pre req to something requires that
        //thing as a pre req or earlier thing (A CYCLE). 
        //we exploit cycles by using backtracking + a visited set, so you 
        //explore a path and if its valid backtrack and go for next path (path
        //will be down each different neigbor you take. All neigbors must lead
        //to a good path, if we going down a path and encounter a visited node 
        //thats it you can't do it.  
        //we will run this recursion on all courses 0 - n-1 as you could have 
        //courses with no links at all and have 2 separate graphs. 
        HashMap<Integer, ArrayList<Integer>> mp = new HashMap<>(); 
        HashSet<Integer> set = new HashSet<>(); 
        for(int[] c : prerequisites) {
            int crs = c[0]; 
            int des = c[1]; 
            if(mp.containsKey(crs)){
                mp.get(crs).add(des);
            } else {
                mp.put(crs, new ArrayList<Integer>()); 
                mp.get(crs).add(des);
            }
        }
        for(int i = 0; i < numCourses; i++) {
            if(!dfs(mp, set, i)) return false; 
        }
        return true; 
    }
    public boolean dfs(HashMap<Integer, ArrayList<Integer>> mp, 
    HashSet<Integer> set, int i) {
        if(set.contains(i)) return false; 
        if(mp.get(i) == null) return true; 
        set.add(i); 
        for(int n : mp.get(i)){
            if(!dfs(mp, set, n)) return false; 
        }
        set.remove(i); 
        mp.put(i, null); 
        return true; 
    }
}
