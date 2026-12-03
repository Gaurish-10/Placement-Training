#include <iostream>
using namespace std;

int main()
{
    int arr[4][3]={{1,0,0},{1,2,1},{1,1,1},{1,0,0}};
    int count=0;
    for (int i=0;i<4;i++)
    {
        for (int j=0;j<3;j++)
        { //Simple if condition to check the occurance of 1 and intially count is 0 every time it found 1 it increment it by 1
            if (arr[i][j]==1)  
                count++;
        }
    }
    cout<<"The Occurance of 1 in this Matrix is "<<count<<" times";
}
