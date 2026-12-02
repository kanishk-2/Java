public class NestedForPattern {
    public static void main(String[] args) {

        // Example 01
        // Expected Output:
        // 1234
        // 1234
        // 1234
        System.out.println("--- Example 01 ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 02
        // Expected Output:
        // 5555
        // 4444
        // 3333
        System.out.println("\n--- Example 02 ---");
        for (int i = 5; i >= 3; i--) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i);
            }
            System.out.println();
        }

        // Example 03
        // Expected Output:
        // 4321
        // 4321
        // 4321
        System.out.println("\n--- Example 03 ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 4; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 04
        // Expected Output:
        // 1111
        // 2222
        // 3333
        // 4444
        System.out.println("\n--- Example 04 ---");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i);
            }
            System.out.println();
        }

        // Example 05
        // Expected Output:
        // 1234
        // 234
        // 34
        // 4
        System.out.println("\n--- Example 05 ---");
        for (int i = 1; i <= 4; i++) {
            for (int j = i; j <= 4; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 06
        // Expected Output:
        // 4321
        // 432
        // 43
        // 4
        System.out.println("\n--- Example 06 ---");
        for (int i = 1; i <= 4; i++) {
            for (int j = 4; j >= i; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 07
        // Expected Output:
        // 4444
        // 333
        // 22
        // 1
        System.out.println("\n--- Example 07 ---");
        for (int i = 4; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(i);
            }
            System.out.println();
        }

        // Example 08
        // Expected Output:
        // 12345
        // 1234
        // 123
        // 12
        System.out.println("\n--- Example 08 ---");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 6 - i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 09
        // Expected Output:
        // 135
        // 135
        // 135
        System.out.println("\n--- Example 09 ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 5; j += 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 10
        // Expected Output:
        // 8642
        // 8642
        // 8642
        System.out.println("\n--- Example 10 ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 8; j >= 2; j -= 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 11
        // Expected Output:
        // 9753
        // 753
        // 53
        System.out.println("\n--- Example 11 ---");
        for (int i = 9; i >= 5; i -= 2) {
            for (int j = i; j >= 3; j -= 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 12
        // Expected Output:
        // 2468
        // 468
        // 68
        // 8
        System.out.println("\n--- Example 12 ---");
        for (int i = 2; i <= 8; i += 2) {
            for (int j = i; j <= 8; j += 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 13
        // Expected Output:
        // 2345
        // 3456
        // 4567
        // 5678
        System.out.println("\n--- Example 13 ---");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i + j);
            }
            System.out.println();
        }

        // Example 14
        // Expected Output:
        // 1 2 3 4
        // 2 4 6 8
        // 3 6 9 12
        System.out.println("\n--- Example 14 ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print((i * j) + " ");
            }
            System.out.println();
        }

        // Example 15
        // Expected Output:
        // 4321
        // 321
        // 21
        // 1
        System.out.println("\n--- Example 15 ---");
        for (int i = 4; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 16
        // Expected Output:
        // 5678
        // 456
        // 34
        // 2
        System.out.println("\n--- Example 16 ---");
        for (int i = 5; i >= 2; i--) {
            for (int j = 1; j <= i - 1; j++) {
                System.out.print(i + j - 1);
            }
            System.out.println();
        }

        // Example 17
        // Expected Output:
        // 54321
        // 5432
        // 543
        // 54
        System.out.println("\n--- Example 17 ---");
        for (int i = 1; i <= 4; i++) {
            for (int j = 5; j >= i; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 18
        // Expected Output:
        // 12345
        // 2345
        // 345
        // 45
        // 5
        System.out.println("\n--- Example 18 ---");
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j <= 5; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 19
        // Expected Output:
        // 642
        // 531
        // 420
        System.out.println("\n--- Example 19 ---");
        for (int i = 6; i >= 4; i--) {
            for (int j = i; j >= i - 4; j -= 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Example 20
        // Expected Output:
        // 1234
        // 234
        // 34
        // 4
        System.out.println("\n--- Example 20 ---");
        for (int i = 1; i <= 4; i++) {
            for (int j = i; j <= 4; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
