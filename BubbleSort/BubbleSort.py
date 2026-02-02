test = [
    # --- Group 1: Edge Cases (Empty, Single, Small) ---
    [], 
    [42], 
    [1, 2], 
    [2, 1], 
    [5, 5, 5, 5],
    
    # --- Group 2: Already Sorted ---
    [1, 2, 3, 4, 5], 
    list(range(20)), 
    list(range(100)),
    [10, 20, 30, 40, 50, 60, 70, 80],
    [-10, -5, 0, 5, 10],

    # --- Group 3: Reverse Sorted (The "Worst Case") ---
    [5, 4, 3, 2, 1],
    list(range(20, 0, -1)),
    list(range(100, 0, -1)),
    [90, 80, 70, 60, 50, 40, 30],
    [10, 0, -10, -20],

    # --- Group 4: Nearly Sorted (Only 1-2 elements out of place) ---
    [1, 2, 3, 5, 4, 6, 7, 8],
    [10, 1, 2, 3, 4, 5, 6, 7, 8, 9],
    [0, 1, 2, 3, 4, 5, 6, 7, 9, 8],
    [1, 5, 3, 4, 2, 6],
    [2, 1, 3, 4, 5, 6, 7, 8, 10, 9],

    # --- Group 5: Many Duplicates ---
    [1, 2, 1, 2, 1, 2],
    [5, 5, 1, 1, 5, 5, 1, 1],
    [3, 3, 3, 1, 3, 3, 3],
    [1, 0, 1, 0, 1, 0, 1, 0],
    [9, 9, 8, 8, 7, 7, 9, 9],

    # --- Group 6: Random Integers (Small to Medium) ---
    [23, 1, 56, 3, 12, 9, 0],
    [102, 54, 18, 2, 99, 43],
    [7, 3, 9, 1, 5, 2, 8, 4, 6],
    [50, 10, 40, 20, 30],
    [100, 2, 56, 34, 89, 12, 44, 21],

    # --- Group 7: Negative Numbers & Large Ranges ---
    [-5, -1, -10, -3, -2],
    [1000, -1000, 500, -500, 0],
    [-88, 12, -45, 67, -1, 0],
    [10**6, 500, 10**2, 10**5],
    [-999, -998, -1000, -997],

    # --- Group 8: Floating Point Numbers ---
    [0.5, 0.1, 0.9, 0.4, 0.2],
    [1.1, 1.01, 1.001, 1.2],
    [-0.5, 0.5, -0.1, 0.1],
    [3.14, 2.71, 1.41, 1.61],
    [10.5, 10.2, 10.8, 10.1],

    # --- Group 9: Mixed Large Random Sets ---
    [64, 34, 25, 12, 22, 11, 90],
    [8, 4, 2, 1, 15, 12, 10, 5, 3],
    [19, 17, 13, 11, 7, 5, 3, 2],
    [45, 22, 11, 33, 77, 99, 88, 1],
    [12, 15, 10, 11, 14, 13],

    # --- Group 10: Special Patterns ---
    [1, 10, 2, 9, 3, 8, 4, 7], # Zig-Zag
    [5, 1, 5, 1, 5, 1],         # Oscillating
    [100, 1, 100, 1, 100],      # High-Low
    [1, 2, 3, 4, 5, 0],         # Almost sorted (min at end)
    [9, 0, 1, 2, 3, 4, 5]       # Almost sorted (max at start)
]
class BubbleSort:   
    def sort(self, arr: list) -> list:
        RNG: int = len(arr)
        for i in range(RNG):
            for IDX in range(RNG):
                if ((IDX+1) < RNG) and (arr[IDX] > arr[IDX+1]):
                    arr[IDX+1], arr[IDX] = arr[IDX], arr[IDX+1]
            RNG -= 1    
        return arr 
    
bubble_sort = BubbleSort()

for arr in test:
    print(bubble_sort.sort(arr=arr))