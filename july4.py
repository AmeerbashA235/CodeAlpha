# def longest(arr, target):
#     arr = sorted(set(arr))

#     for i in reversed(arr):
#         if i <= target:
#             return i

#     return None

# print(longest([1, 2, 8, 10, 10, 12, 19], 11))



def longest(arr, target):
    arr = sorted(set(arr))

    for i in reversed(arr):
        if i <= target:
            return i-1

    return None

print(longest([1, 2, 4, 8, 10, 10, 12, 19], 11))

def longest(arr,target):
    arr = sorted(set(arr))

    for i in reversed(arr):
        if i <= target:
            return i-1

    return None
print(longest([1,2,3,4,4,4,5,6,7,8],7))