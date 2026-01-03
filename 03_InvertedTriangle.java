//課題3：サイズを示す数値の入力を受け、何かの文字で例のような逆三角形を表示するプログラムを作成をお願いします！サイズ 4 の例
//＊＊＊＊＊＊＊
//　＊＊＊＊＊
//　　＊＊＊
//　　　＊

import java.util.Scanner;

public class InvertedTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("サイズを入力してください：");
        int size =scanner.nextInt();
        
        if (size <= 0) {
            System.out.println("正の整数を入力してください");
            return;
        }

        for (int i = 0; i < size; i++) {
            for (int space = 0; space < i; space++) {
                System.out.print("　");
            }

            for (int star = 0; star < (size - i) * 2 - 1; star++) {
                System.out.print("＊");
            }

            System.out.println();
        }
    }
}