class BruteForce059 {
    public int minMeetingRooms(int[][] intervals) {
        int maximum = 0;

        for (int[] candidate : intervals) {
            int time = candidate[0];
            int active = 0;

            for (int[] meeting : intervals) {
                if (meeting[0] <= time && time < meeting[1]) {
                    active++;
                }
            }
            maximum = Math.max(maximum, active);
        }
        return maximum;
    }
}
