class Solution {
    public int maxProduct(int n) {
        int max1 = 0, max2 = 0;
        while( n != 0 ){
            int ld = n % 10;

            if(ld > max1){
                max2 = max1;
                max1 = ld;
            }else if (ld > max2) {
                max2 = ld;
            }

            n = n/10;
        }


        return max1*max2;
    }
}



// nlogn
// class Solution {
//     public int maxProduct(int n) {
//         ArrayList<Integer> arr = new ArrayList<>();

//         while(n != 0){
//             int ld = n%10;
//             arr.add(ld);
//             n /= 10;
//         }
//         int res = 0;
//         if(arr.size() > 1){
//             Collections.sort(arr);
//             int max1 = arr.get(arr.size()-1);
//             int max2 = arr.get(arr.size()-2);
//             res =  max1*max2;
//         }

//         return res;
//     }
// }