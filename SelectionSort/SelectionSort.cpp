#include <iostream>
#include <algorithm>
#include <vector>
using namespace std;

vector<int> selection_sort(vector<int> array){
    vector<int> arr = array;
    for (int idx = 0; idx < arr.size(); idx++){
        for (int itm = 0; itm < arr.size(); itm++){
            if(arr[itm] > arr[idx]){
                swap(arr[itm], arr[idx]);
            }
        }
    }
    return arr;
}

int main(){
    for (int i = 0; i < test.size(); i++{
        
    })
        vector<int> arr = selection_sort({10, -5, 3, 0, -2, 7});
    for (int x: arr){
        cout << x;
    }
    return 0;
}