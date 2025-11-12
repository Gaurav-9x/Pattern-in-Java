public class pattern11 {
    public static void main(String[] arr)
    {
        int n = 4;
        for(int i=1;i<=n;i++)
        {
            for(int j=n;j>=i;j--)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=n;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
// solid Rhombus
// ****
// ****
// ****
// ****