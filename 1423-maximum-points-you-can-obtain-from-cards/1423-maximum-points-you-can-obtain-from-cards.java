
class Solution {
    public int maxScore(int[] cardPoints, int k) {

        int n = cardPoints.length;

        int leftSum = 0;
        int rightSum = 0;

        int maxSum = 0;

        // First, pick all k cards from the left
        for (int i = 0; i < k; i++) {
            leftSum += cardPoints[i];
        }

        maxSum = leftSum;

        // Now gradually replace left cards with right cards
        for (int i = 0; i < k; i++) {

            leftSum -= cardPoints[k - 1 - i];

            rightSum += cardPoints[n - 1 - i];

            maxSum = Math.max(maxSum, leftSum + rightSum);
        }

        return maxSum;
    }
}
