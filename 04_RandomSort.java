//課題4：正数の入力を受けて、入力された数値の個数のランダムに生成された正数を、数字が大きい順番にソートして出力するアルゴリズムを作ってください。
//補足：ランダムに生成された正数は1〜30までの間の数字にしましょう！
//注意点：ソートには複数のやり方があります。今回は、for文と、if文だけでできるソートアルゴリズムの実装をお願いします！追加ライブラリやクラスに付属の関数は使わないで、for文とif文で実装することを期待してます。

//入力例：入力数字が5の場合
//出力例：
//生成された数字は、１、９、1４、20、4です。
//大きい順に並べると、20,14,9,4,1です。

//入力例：入力数字が8の場合
//出力例：
//生成された数字は、５、３、24、11、1、11、8、20です。
//大きい順に並べると、24、20、11、11、8、5、3、1です。

import java.util.Scanner;

public class RandomSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("数字を入力してください：");
        int count =scanner.nextInt();
        
        if (count <= 0) {
            System.out.println("正の整数を入力してください");
            return;
        }

        int[] numbers = new int[count];

        for (int i = 0; i < count; i++) {
            numbers[i] = (int)(Math.random() * 30) + 1;
        }

        System.out.print("生成された数字は、");
        printArray(numbers);

        bubbleSortDescending(numbers);

        System.out.print("大きい順に並べると、");
        printArray(numbers);
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print("、");
            }
        }
        System.out.println("　です");
    }

    public static void bubbleSortDescending(int[] array) {
        
        for (int i = 0; i < array.length - 1; i++) {
            
            for (int j = 0; j < array.length - 1 - i; j++) {
                
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}