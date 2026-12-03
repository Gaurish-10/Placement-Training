#include <iostream>
using namespace std;

int main()
{
    int nums[3][3]={{1,4,1},{4,4,4},{8,4,1}};
    int max=0;
    int sum=0;
    int row=0;
    for (int i=0;i<3;i++)
    {
        sum=0;
        for (int j=0;j<3;j++) //Sum all the elements of a row
        {
            sum+=nums[i][j];
        }
        if (sum>max) // Update max value if it is greater than previous row sum
        {
            max=sum;
            row=i+1;
        }
    }
    cout<<"The Maximum Row sum is "<<max<<" of row "<<row;
}
