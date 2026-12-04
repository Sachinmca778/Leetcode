class Solution {

    public boolean isValidEating(int[] piles, int speed, int h) {
        int totalHours =0;
        for(int pile : piles) {
            totalHours = totalHours + (int) Math.ceil(((double)pile/speed));
        }

        return totalHours <= h;

    }

    public int minEatingSpeed(int[] piles, int h) {
        int min = 1;

        int max = Integer.MIN_VALUE;

        for (int i=0;i<piles.length;i++) {
            max = Math.max(max, piles[i]);
        }
        System.out.println(max+"max");

        int low =min;
        int high = max;

        while(low<high) {
        //   int  mid = (low+high)/2;
                      int mid = low + (high - low) / 2;


            if(isValidEating(piles,mid,h )) {
                //search to left side
                high = mid;
            } else {
                //search to right side
                low = mid +1;
            }
        }
        return low;

    }
}