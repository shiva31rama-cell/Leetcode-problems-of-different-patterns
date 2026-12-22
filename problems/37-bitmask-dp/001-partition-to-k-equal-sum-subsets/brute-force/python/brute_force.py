def brute_force(nums: list[int], k: int) -> bool:
    total = sum(nums)
    if total % k:
        return False
    target = total // k
    bucket_sums = [0] * k

    def place(index: int) -> bool:
        if index == len(nums):
            return all(total == target for total in bucket_sums)

        for bucket in range(k):
            if bucket_sums[bucket] + nums[index] > target:
                continue
            bucket_sums[bucket] += nums[index]
            if place(index + 1):
                return True
            bucket_sums[bucket] -= nums[index]

        return False

    return place(0)

