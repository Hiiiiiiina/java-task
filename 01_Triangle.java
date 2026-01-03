//課題1：サイズを示す数値の入力を受け、何かの文字で例のような三角形を表示するプログラムを作成をお願いします！サイズ 4 の例

// $
// $$
// $$$
//$$$$

import java.util.Scanner;

public class Triangle {
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("サイズを入力してください");
    int size = scanner.nextInt();

    if (size <= 0) {
        System.out.println("正の整数を入力してください：");
        return;
    }

    for (int i = 1; i <= size; i++) {
        for (int j = 1; j <= i; j++) {
            System.out.print("$");
        }
        System.out.println();
    }
  }
}