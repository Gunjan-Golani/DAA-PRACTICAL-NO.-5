import java.util.*;
public class LRS {
    static class Cost {
        int val;  
        char dir;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    void findLRS(String a) {
        int m = a.length();
        int n = m;  

        Cost[][] c = new Cost[m + 1][n + 1];

        
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                c[i][j] = new Cost();
            }
        }

     
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
             
                if (a.charAt(i - 1) == a.charAt(j - 1) && i != j) {
                    c[i][j].val = c[i - 1][j - 1].val + 1;
                    c[i][j].dir = 'D';  
                } else {
                    c[i][j].val = max(c[i - 1][j].val, c[i][j - 1].val);
                    if (c[i - 1][j].val >= c[i][j - 1].val) {
                        c[i][j].dir = 'U'; 
                    } else {
                        c[i][j].dir = 'S';  
                    }
                }
            }
        }

        System.out.println("Length of LRS: " + c[m][n].val);

        System.out.print("LRS: ");
        printLRS(a, c, m, n);
    }

    void printLRS(String a, Cost[][] c, int i, int j) {
        if (i == 0 || j == 0) {
            return;  
        }

        if (c[i][j].dir == 'D') {
            printLRS(a, c, i - 1, j - 1);
            System.out.print(a.charAt(i - 1));
        } else if (c[i][j].dir == 'U') {
            printLRS(a, c, i - 1, j);
        } else {
            printLRS(a, c, i, j - 1);
        }
    }

    public static void main(String[] args) {
        LRS lrs = new LRS();
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the string : ");
        String a=sc.nextLine();
        lrs.findLRS(a);
    }
}