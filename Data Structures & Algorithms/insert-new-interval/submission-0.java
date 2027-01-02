class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int mergeStart = newInterval[0];
        int mergeEnd = newInterval[1];
        int index = 0;
        List<int[]> mergedList = new ArrayList<>();

        while (index < n && intervals[index][1] < mergeStart) {
            mergedList.add(intervals[index++]);
        }

        while (index < n && intervals[index][0] <= mergeEnd) {
            mergeStart = Math.min(intervals[index][0], mergeStart);
            mergeEnd = Math.max(intervals[index][1], mergeEnd);
            index++;
        }

        mergedList.add(new int[] {mergeStart, mergeEnd});

        while (index < n && intervals[index][0] > mergeEnd) {
            mergedList.add(intervals[index++]);
        }

        return mergedList.toArray(new int[mergedList.size()][]);
    }
}
