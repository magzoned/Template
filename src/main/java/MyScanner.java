import java.util.Scanner;


public class MyScanner {
    private static Scanner myScanner = new Scanner(System.in);

    public  static  Scanner getMyScanner() {return  myScanner;}

    public static  void closeMyScanner()
    {
        if (myScanner != null)
        {
            myScanner.close();
        }
    }
}

