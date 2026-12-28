class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int total = 0;
        int n = cardPoints.length;
        for(int i:cardPoints){
            total += i;
        }
        int size = n-k;
        int sum = 0;
        for(int i=0;i<size;i++){
            sum += cardPoints[i];
        }

        int minSum = sum;

        for(int i=size;i<n;i++){
            sum -= cardPoints[i-size];
            sum += cardPoints[i];
            minSum = Math.min(sum,minSum);
        }
        return total-minSum;

    }
}