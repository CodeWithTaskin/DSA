class BinarySearch:
    def ascending(self, arr: list[int | float]) -> bool:
        first: int | float = arr[0]
        second: int | float = arr[1]
        
        if first < second:
            return True
        else:
            False

    def search(self, arr: list[int | float], key: int | float) -> int:
        ascending: bool = self.ascending(arr=arr)
        
        start: int = 0
        end: int = len(arr) - 1
        
        while start <= end:
            mid: int = start + ((end-start) / 2)
            if arr[mid] == key:
                return mid
            elif arr[mid] < key:
                if ascending:
                    start = mid + 1
                else:
                    end = mid -1    
            else:
                if ascending:
                    end = mid - 1    
                else:
                    start = mid + 1 
        return -1              
                       
