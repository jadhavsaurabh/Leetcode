/*
from every building run bfs & sum the distance at each empty level, at the end find the min where reachcount matches with building count
*/
class Solution {
    public void bfs(int i, int j, int[][] grid, int[][] distanceSum, int[][] reachCount) {
        int[][] dirs = new int[][]{{-1, 0}, {0, -1}, {1, 0}, {0, 1}};

        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        q.offer(new int[]{i, j, 0});
        vis[i][j] = true;

        while (!q.isEmpty()) {
            int[] popped = q.poll();
            int poppedi = popped[0];
            int poppedj = popped[1];
            int dist = popped[2];

            for (int[] dir : dirs) {
                int nexti = poppedi + dir[0];
                int nextj = poppedj + dir[1];

                if (nexti < 0 || nextj < 0 || nexti >= grid.length || nextj >= grid[0].length) continue;
                if (!vis[nexti][nextj] && grid[nexti][nextj] == 0) {
                    vis[nexti][nextj] = true;
                    distanceSum[nexti][nextj] += (dist + 1);
                    reachCount[nexti][nextj]++;
                    q.offer(new int[]{nexti, nextj, (dist + 1)});
                }
            }
        }
    }

    public int shortestDistance(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;

        int buildingCount = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 1) {
                    buildingCount++;
                }
            }
        }

        int[][] distanceSum = new int[r][c];
        int[][] reachCount = new int[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 1) {
                    bfs(i, j, grid, distanceSum, reachCount);
                }
            }
        }

        int min = Integer.MAX_VALUE;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0 && reachCount[i][j] == buildingCount) {
                    min = Math.min(distanceSum[i][j], min);
                }
            }
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }
}
