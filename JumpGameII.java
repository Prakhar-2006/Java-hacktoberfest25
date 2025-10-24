public class JumpGameII {
    public static int jump(int[] nums) {
        if (nums == null || nums.length <= 1) return 0;
        int jumps = 0, currentEnd = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= nums.length - 1) break;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        int[][] tests = {
            {2, 3, 1, 1, 4},
            {2, 3, 0, 1, 4},
            {1, 1, 1, 1},
            {0},
            {2, 0, 2, 0, 1}
        };
        for (int[] t : tests) {
            System.out.println("nums = " + java.util.Arrays.toString(t) +
                               " -> min jumps = " + jump(t));
        }
    }
}
