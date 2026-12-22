def brute_force(nums: list[int]) -> list[list[int]]:
    unique_triplets: set[tuple[int, int, int]] = set()

    for first in range(len(nums)):
        for second in range(first + 1, len(nums)):
            for third in range(second + 1, len(nums)):
                if nums[first] + nums[second] + nums[third] == 0:
                    triplet = tuple(sorted((
                        nums[first], nums[second], nums[third]
                    )))
                    unique_triplets.add(triplet)

    return [list(triplet) for triplet in unique_triplets]

