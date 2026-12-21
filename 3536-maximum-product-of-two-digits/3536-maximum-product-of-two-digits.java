class Solution {
    public int maxProduct(int n) {
        ArrayList<Integer> arr = new ArrayList<>();

        while(n != 0){
            int ld = n%10;
            arr.add(ld);
            n /= 10;
        }
        int res = 0;
        if(arr.size() > 1){
            Collections.sort(arr);
            int max1 = arr.get(arr.size()-1);
            int max2 = arr.get(arr.size()-2);
            res =  max1*max2;
        }

        return res;
    }
}