import math
test = [
    {"arr": [1, 3, 5, 6], "target": 5},
    {"arr": [1, 3, 5, 6], "target": 1},
    {"arr": [1, 3, 5, 6], "target": 6},
    {"arr": [1, 3, 5, 6], "target": 2},
    {"arr": [1, 3, 5, 6], "target": 0},
    {"arr": [1, 3, 5, 6], "target": 7},
    {"arr": [5], "target": 5},
    {"arr": [5], "target": 2},
    {"arr": [5], "target": 10},
    {"arr": [10, 20, 30, 40, 50], "target": 25}
]

def binary_search(arr: list[int | float], key: int | float) -> int:
    start: int = 0
    end: int = len(arr) - 1
    last: int = -1
    
    while start <= end:
        mid: int = math.ceil(int((start + end) / 2))
        
        if arr[mid] == key:
            return mid
        elif arr[mid] < key:
            start = mid + 1
        else:
            end = mid - 1
            last = mid
               
    if key > arr[-1]:
        return (len(arr) - 1) + 1
    else:
        return last 
for i in range(len(test)):      
    print(binary_search(test[i]['arr'],test[i]['target']))         