#include <iostream>
using namespace std;

int main()
{
    int nums[3][3]={{1,4,1},{4,4,4},{8,4,1}};
    int max=0;
    int sum=0;
    int col=0;
    for (int i=0;i<3;i++)
    {
        sum=0;
        for (int j=0;j<3;j++)
        {
            sum+=nums[j][i]; // Just Switching i and j gives row now we are traversing column by column
        }
        if (sum>max)
        {
            max=sum;
            col=i+1;
        }
    }
    cout<<"The Maximum column sum is "<<max<<" of column "<<col;
}
