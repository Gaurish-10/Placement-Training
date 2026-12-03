#include <iostream>
using namespace std;

int main()
{
    int arr[3][2];  //Intializing the 2 Array or we can say Matrix with size
    cout<<"Enter the Elements of the Matix: "<<endl;
    
  //Taking Input for the Matrix from the user
    for (int i=0;i<3;i++) // i loop is for rows
    {
        for (int j=0;j<2;j++) // j loop for coloumns
        {
            cin>>arr[i][j];
        }
    }
    for (int i=0;i<3;i++)  // Printing the Matrix
    {
        for (int j=0;j<2;j++)
        {
            cout<<arr[i][j]<<" ";
        }
        cout<<endl;
    }
}
