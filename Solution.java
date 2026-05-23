import java.util.*;

class Solution {

    HashMap<Integer, Integer> map = new HashMap<>();
    HashMap<String, Boolean> dp = new HashMap<>();

    public boolean canCross(int[] stones) {

        for (int i = 0; i < stones.length; i++) {
            map.put(stones[i], i);
        }

        return solve(0, 0, stones);
    }

    private boolean solve(int index, int jump, int[] stones) {

        // reached last stone
        if (index == stones.length - 1) {
            return true;
        }

        String key = index + "," + jump;

        // memoization
        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        // try jump-1, jump, jump+1
        for (int nextJump = jump - 1;
             nextJump <= jump + 1;
             nextJump++) {

            // invalid jump
            if (nextJump <= 0) {
                continue;
            }

            int nextPosition = stones[index] + nextJump;

            // stone exists?
            if (map.containsKey(nextPosition)) {

                int nextIndex = map.get(nextPosition);

                if (solve(nextIndex, nextJump, stones)) {
                    dp.put(key, true);
                    return true;
                }
            }
        }

        dp.put(key, false);
        return false;
    }
}