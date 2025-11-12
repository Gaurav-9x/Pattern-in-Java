public class pattern10 {
    public static void main(String[] arr)
    {
        int n = 4;
        for(int i=1;i<=n;i++)
        {
            for(int l=1;l<=i;l++)
            {
                System.out.print("*");
            }
            for(int l=1;l<=n-i;l++)
            {
                System.out.print(" ");
            }
            for(int r=1;r<=n-i;r++)
            {
                System.out.print(" ");
            }
            for(int r=1;r<=i;r++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--)
        {
            for(int l=1;l<=i;l++)
            {
                System.out.print("*");
            }
            for(int l=1;l<=n-i;l++)
            {
                System.out.print(" ");
            }
            for(int r=1;r<=n-i;r++)
            {
                System.out.print(" ");
            }
            for(int r=1;r<=i;r++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
// Butterfly pattern
// *      *
// **    **
// ***  ***
// ********
// ********
// ***  ***
// **    **
// *      *
