// class Solution {
//     public List<Integer> partitionLabels(String s) {
//         HashMap<Character, Integer> mp = new HashMap<>(); 
//         HashSet<Character> set = new HashSet<>(); 
//         for(char c : s.toCharArray()){
//             mp.put(c, mp.getOrDefault(c, 0) + 1); 
//         }
//         int l = 0; 
//         List<Integer> out = new ArrayList<>(); 
//         for(int r = 0; r < s.length(); r++){
//             if(!set.contains(s.charAt(r))) set.add(s.charAt(r));
//             mp.put(s.charAt(r), mp.get(s.charAt(r))-1); 
//             if(mp.get(s.charAt(r)) == 0) set.remove(s.charAt(r)); 
//             if(set.isEmpty()){
//                 out.add(r-l+1);
//                 l = r+1; 
//             } 
//         }
//         return out; 
//     }
// }
//optimsied
public class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            lastIndex.put(s.charAt(i), i);
        }

        List<Integer> res = new ArrayList<>();
        int size = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            size++;
            end = Math.max(end, lastIndex.get(s.charAt(i)));

            if (i == end) {
                res.add(size);
                size = 0;
            }
        }
        return res;
    }
}