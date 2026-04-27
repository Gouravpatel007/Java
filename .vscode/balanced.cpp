#include<bits/stdc++.h>
using namespace std;

int main(){
    int n;
    cin>>n;

    if(n%2 == 0){
        cout<<"The number is not balanced";
        return 0;
    }

    int arr[n];

    for(int i=0;i<n;i++){
        cin>>arr[i];
        cout<<" ";
    }
    
    int mid = n/2;
    int left = 0;

    int right = 0;

    for(int i=0;i<mid;i++){
     left += arr[i];
    }

    for(int i=mid+1;i<n;i++){
     right += arr[i];
    }

    if(left == right){
     cout<<"Balanced";
    }
    else{
     cout<<"Not Balanced";
    }

    return 0;
}