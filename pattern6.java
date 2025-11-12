public class pattern6 {
    public static void main(String[] arr)
    {
        int n = 5;
        //outer loop
        for(int i=1;i<=n;i++)
        {
            //Inner loop
            for(int j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

// 1
// 12
// 123
// 1234
// 12345
