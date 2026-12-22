def brute_force(nums1: list[int], nums2: list[int]) -> list[int]:
    answer = []

    for value in nums1:
        position = nums2.index(value)
        next_greater = -1

        for candidate in nums2[position + 1:]:
            if candidate > value:
                next_greater = candidate
                break

        answer.append(next_greater)

    return answer

