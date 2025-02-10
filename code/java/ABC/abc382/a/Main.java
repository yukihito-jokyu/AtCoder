package ABC.abc382.a;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // N, D の取得
        int N = scanner.nextInt();
        int D = scanner.nextInt();
        scanner.nextLine(); // 改行を消費

        // S の取得
        String S = scanner.nextLine();

        // "." のカウント
        int ans = 0;
        for (char c : S.toCharArray()) {
            if (c == '.') {
                ans++;
            }
        }

        // 出力
        System.out.println(ans + D);

        scanner.close();
    }
}
