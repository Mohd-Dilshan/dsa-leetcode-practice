// class Solution {
//     public int findCenter(int[][] edges) {
//         if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]){
//             return edges[0][0];
//         }else {
//             return edges[0][1];
//         }
//     }
// }

// class Solution {
//     public int findCenter(int[][] edges) {
//         Map<Integer, Integer> degree = new HashMap<>();

//         for (int[] edge : edges) {
//             int u = edge[0];
//             int v = edge[1];

//             degree.put(u, degree.getOrDefault(u, 0) + 1);
//             degree.put(v, degree.getOrDefault(v, 0) + 1);
//         }

//         for (Map.Entry<Integer, Integer> entry : degree.entrySet()) {
//             if (entry.getValue() == edges.length) {
//                 return entry.getKey(); // star graph center node
//             }
//         }

//         return -1;
//     }
// }

class Solution {
    public int findCenter(int[][] edges) {
        int[] first = edges[0]; // {a, b}
        int[] second = edges[1]; // {c, a}

        if (first[0] == second[0] || first[0] == second[1]) {
            return first[0];
        }

        return first[1];
    }
}

