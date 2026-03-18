package chap_04;

public class _06_NesteLoop {
    static void main(String[] args) {
        //이중반복문
        for (int i=0;i<5;i++){
            for (int k=4-i;k>0;k--)
                System.out.print(" ");
            for (int j=0;j<i+1;j++)
                System.out.print("*");
            System.out.println();
        }
    }
}
