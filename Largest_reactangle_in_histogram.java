package pkg;

public class Largest_reactangle_in_histogram {
    public static void main(String[] args) {
        // int[] heights = { 2, 1, 5, 6, 2, 3 };
        int[] heights = { 2, 4 };
        int ans = largestRectangleArea(heights);
        System.out.println(ans);
    }

    // optimised approach
    static int largestRectangleArea(int[] heights) {

    }

    // brute force go tle
    static int largestRectangleAreaBrute(int[] heights) {
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < heights.length; i++) {
            int maxHeight = heights[i];
            int l = i - 1;
            while (l >= 0 && heights[l] >= maxHeight) {
                l--;
            }
            int r = i + 1;
            while (r < heights.length && heights[r] >= maxHeight) {
                r++;
            }
            int wdt = r - l - 1;
            int newAns = maxHeight * wdt;
            ans = Math.max(ans, newAns);
        }
        return ans;
    }

    // using two pointer aproach
    // static int largestRectangleArea(int[] heights) {
    // int ans = Integer.MIN_VALUE;
    // int left = 0;
    // int right = heights.length - 1;
    // while (left <= right) {
    // int wdt = right - left;
    // if (right - left <=1){
    // wdt += 1;
    // }
    // int hgt = Math.min(heights[left], heights[right]);
    // int area = wdt * hgt;
    // ans = area > ans ? area : ans;
    // if (heights[left] < heights[right]) {
    // left++;
    // } else {
    // right--;
    // }
    // }
    // return ans;
    // }
}
