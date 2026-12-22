def brute_force(greed: list[int], cookies: list[int]) -> int:
    used = [False] * len(cookies)

    def assign(child: int) -> int:
        if child == len(greed):
            return 0

        best = assign(child + 1)

        for cookie in range(len(cookies)):
            if not used[cookie] and cookies[cookie] >= greed[child]:
                used[cookie] = True
                best = max(best, 1 + assign(child + 1))
                used[cookie] = False

        return best

    return assign(0)

