import java.util.*;

class Solution {
    public boolean containsNearbyAlmostDuplicate(
        int[] nums, int indexDiff, int valueDiff) {

        if (valueDiff < 0) return false;

        Map<Long, Long> map = new HashMap<>();

        long width = (long) valueDiff + 1;

        for (int i = 0; i < nums.length; i++) {

            long num = nums[i];

            // Calculate bucket ID
            long bucket = getBucket(num, width);

            // Check current bucket
            if (map.containsKey(bucket)) {
                return true;
            }

            // Check left bucket
            if (map.containsKey(bucket - 1) &&
                num - map.get(bucket - 1) <= valueDiff) {
                return true;
            }

            // Check right bucket
            if (map.containsKey(bucket + 1) &&
                map.get(bucket + 1) - num <= valueDiff) {
                return true;
            }

            // Add current number
            map.put(bucket, num);

            // Maintain index window
            if (i >= indexDiff) {
                long oldNum = nums[i - indexDiff];
                map.remove(getBucket(oldNum, width));
            }
        }

        return false;
    }

    private long getBucket(long num, long width) {
        if (num >= 0) {
            return num / width;
        }

        return ((num + 1) / width) - 1;
    }
}
