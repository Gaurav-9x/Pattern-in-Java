public class pattern5 {
    public static void main(String[] arr)
    {
        int r=4;
        for(int i=1;i<=r;i++)
        {
            // this loop for print space
            for(int j=1;j<=r-i;j++)
            {
                System.out.print(" ");
            }
            // this loop for print star
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

//    *
//   **
//  ***
// ****
