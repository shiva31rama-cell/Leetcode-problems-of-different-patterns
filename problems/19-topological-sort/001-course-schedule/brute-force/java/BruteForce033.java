import java.util.*;

class BruteForce033 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] order = new int[numCourses];
        boolean[] used = new boolean[numCourses];
        return findOrder(0, order, used, prerequisites);
    }

    private boolean findOrder(int position, int[] order, boolean[] used,
                              int[][] prerequisites) {
        if (position == order.length) {
            int[] rank = new int[order.length];
            for (int index = 0; index < order.length; index++) {
                rank[order[index]] = index;
            }
            for (int[] prerequisite : prerequisites) {
                int course = prerequisite[0];
                int required = prerequisite[1];
                if (rank[required] > rank[course]) return false;
            }
            return true;
        }

        for (int course = 0; course < order.length; course++) {
            if (!used[course]) {
                used[course] = true;
                order[position] = course;
                if (findOrder(position + 1, order, used, prerequisites)) {
                    return true;
                }
                used[course] = false;
            }
        }
        return false;
    }
}
