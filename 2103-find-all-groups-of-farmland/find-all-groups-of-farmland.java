
class Solution {
    int r2, c2;

    void dfs(int[][] land, int i, int j) {

        if (i < 0 || j < 0 || i >= land.length ||
            j >= land[0].length || land[i][j] == 0) {
            return;
        }

        land[i][j] = 0;

        r2 = Math.max(r2, i);
        c2 = Math.max(c2, j);

        dfs(land, i + 1, j);
        dfs(land, i - 1, j);
        dfs(land, i, j + 1);
        dfs(land, i, j - 1);
    }

    public int[][] findFarmland(int[][] land) {

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[0].length; j++) {

                if (land[i][j] == 1) {

                    r2 = i;
                    c2 = j;

                    dfs(land, i, j);

                    ans.add(new int[]{i, j, r2, c2});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
