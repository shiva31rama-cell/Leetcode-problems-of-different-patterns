class BruteForce022 {
    public int findContentChildren(int[] greed, int[] cookies) {
        return assign(0, greed, cookies, new boolean[cookies.length]);
    }

    private int assign(int child, int[] greed, int[] cookies, boolean[] used) {
        if (child == greed.length) return 0;

        int best = assign(child + 1, greed, cookies, used);
        for (int cookie = 0; cookie < cookies.length; cookie++) {
            if (!used[cookie] && cookies[cookie] >= greed[child]) {
                used[cookie] = true;
                best = Math.max(best,
                    1 + assign(child + 1, greed, cookies, used));
                used[cookie] = false;
            }
        }
        return best;
    }
}
