// class Solution {
//     public String kthDistinct(String[] arr, int k) {
//         int n = arr.length;
//         HashMap<String, Integer>freq = new HashMap<>();

//         for(int i =0 ;i<n; i++) {
//             freq.put(arr[i], freq.getOrDefault(arr[i], 0) + 1);
//         }
//         int count = 0;
//         for(int i = 0; i<n; i++) {
            
//             if(freq.get(arr[i]) == 1) {
//                 count++;
//             }
//             if(count==k) {
//                 return arr[i];
//             }
//         }
//         return "";
//     }
// }


class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> mp = new HashMap<>();

        for (String str : arr) {
            mp.put(str, mp.getOrDefault(str, 0) + 1);
        }

        for (String str : arr) {
            if (mp.get(str) == 1) {
                k--;
            }

            if (k == 0) {
                return str;
            }
        }

        return "";
    }
}