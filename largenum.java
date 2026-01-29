import java.util.Scanner;
public class largenum {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        int a=scanner.nextInt();
        int b=scanner.nextInt();
        char res=(a<b)?'b':'a';
        System.out.println("Highest is "+res);

    }
}
