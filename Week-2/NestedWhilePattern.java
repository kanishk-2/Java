class NestedWhilePattern {
    public static void main(String[] args) {

        // 01. Basic Rectangular Grid (Printing Row Number i)
        // Expected Output:
        // 1111
        // 2222
        // 3333
        System.out.println("--- 01: Basic Grid (Row i) ---");
        {
            int i = 1;
            while (i <= 3) {
                int j = 1;
                while (j <= 4) {
                    System.out.print(i);
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 02. Basic Rectangular Grid (Printing Column Number j)
        // Expected Output:
        // 1234
        // 1234
        // 1234
        System.out.println("\n--- 02: Basic Grid (Column j) ---");
        {
            int i = 1;
            while (i <= 3) {
                int j = 1;
                while (j <= 4) {
                    System.out.print(j);
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 03. Reverse Column Grid
        // Expected Output:
        // 4321
        // 4321
        // 4321
        System.out.println("\n--- 03: Reverse Columns ---");
        {
            int i = 1;
            while (i <= 3) {
                int j = 4;
                while (j >= 1) {
                    System.out.print(j);
                    j--;
                }
                System.out.println();
                i++;
            }
        }

        // 04. Reverse Row Grid
        // Expected Output:
        // 5555
        // 4444
        // 3333
        System.out.println("\n--- 04: Reverse Rows ---");
        {
            int i = 5;
            while (i >= 3) {
                int j = 1;
                while (j <= 4) {
                    System.out.print(i);
                    j++;
                }
                System.out.println();
                i--;
            }
        }

        // 05. Trap: Missing Inner Variable Reset
        // Expected Output:
        // 1
        // 1
        // 1
        // (j starts at 1, runs to 4 in pass 1, and never resets for later outer passes)
        System.out.println("\n--- 05: Trap - No Inner Reset ---");
        {
            int i = 1;
            int j = 1;
            while (i <= 4) {
                while (j <= 3) {
                    System.out.println(i);
                    j++;
                }
                i++;
            }
        }

        // 06. Shared Loop Variable Increment Inside Inner Loop
        // Expected Output:
        // 1
        // 2
        // 3
        // (Advances outer loop safely so it terminates instead of hanging at i = 4)
        System.out.println("\n--- 06: Shared Increment Inside Inner Loop ---");
        {
            int i = 1;
            int j = 1;
            while (i <= 4 && j <= 3) {
                while (j <= 3 && i <= 4) {
                    System.out.println(i);
                    i++;
                    j++;
                }
                i++;
            }
        }

        // 07. Increasing Triangle (j <= i)
        // Expected Output:
        // 1
        // 12
        // 123
        // 1234
        System.out.println("\n--- 07: Increasing Triangle ---");
        {
            int i = 1;
            while (i <= 4) {
                int j = 1;
                while (j <= i) {
                    System.out.print(j);
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 08. Shrinking Ascending Triangle (j = i to 4)
        // Expected Output:
        // 1234
        // 234
        // 34
        // 4
        System.out.println("\n--- 08: Shrinking Ascending Triangle ---");
        {
            int i = 1;
            while (i <= 4) {
                int j = i;
                while (j <= 4) {
                    System.out.print(j);
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 09. Shrinking Descending Triangle (j = 4 down to i)
        // Expected Output:
        // 4321
        // 432
        // 43
        // 4
        System.out.println("\n--- 09: Shrinking Descending Triangle ---");
        {
            int i = 1;
            while (i <= 4) {
                int j = 4;
                while (j >= i) {
                    System.out.print(j);
                    j--;
                }
                System.out.println();
                i++;
            }
        }

        // 10. Reverse Row-Count Triangle
        // Expected Output:
        // 4444
        // 333
        // 22
        // 1
        System.out.println("\n--- 10: Reverse Row-Count Triangle ---");
        {
            int i = 4;
            while (i >= 1) {
                int j = i;
                while (j >= 1) {
                    System.out.print(i);
                    j--;
                }
                System.out.println();
                i--;
            }
        }

        // 11. Step Increment Pattern (j += 2)
        // Expected Output:
        // 135
        // 135
        // 135
        System.out.println("\n--- 11: Step Increment (j += 2) ---");
        {
            int i = 1;
            while (i <= 3) {
                int j = 1;
                while (j <= 5) {
                    System.out.print(j);
                    j += 2;
                }
                System.out.println();
                i++;
            }
        }

        // 12. Step Decrement Pattern (j -= 2)
        // Expected Output:
        // 8642
        // 8642
        // 8642
        System.out.println("\n--- 12: Step Decrement (j -= 2) ---");
        {
            int i = 1;
            while (i <= 3) {
                int j = 8;
                while (j >= 2) {
                    System.out.print(j);
                    j -= 2;
                }
                System.out.println();
                i++;
            }
        }

        // 13. Multiplication Table Grid (i * j)
        // Expected Output:
        // 1 2 3 4
        // 2 4 6 8
        // 3 6 9 12
        System.out.println("\n--- 13: Multiplication Grid ---");
        {
            int i = 1;
            while (i <= 3) {
                int j = 1;
                while (j <= 4) {
                    System.out.print((i * j) + " ");
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 14. Sum Triangle (i + j)
        // Expected Output:
        // 2
        // 3 4
        // 4 5 6
        // 5 6 7 8
        System.out.println("\n--- 14: Sum Triangle (i + j) ---");
        {
            int i = 1;
            while (i <= 4) {
                int j = 1;
                while (j <= i) {
                    System.out.print((i + j) + " ");
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 15. Square Expression Grid (i^2 + j^2)
        // Expected Output:
        // 2 5 10 17
        // 5 8 13 20
        // 10 13 18 25
        // 17 20 25 32
        System.out.println("\n--- 15: Square Grid (i^2 + j^2) ---");
        {
            int i = 1;
            while (i <= 4) {
                int j = 1;
                while (j <= 4) {
                    System.out.print(((i * i) + (j * j)) + " ");
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 16. Modulo Pattern Grid ((i + j) % 3)
        // Expected Output:
        // 2 0 1 2
        // 0 1 2 0
        // 1 2 0 1
        // 2 0 1 2
        System.out.println("\n--- 16: Modulo Grid ---");
        {
            int i = 1;
            while (i <= 4) {
                int j = 1;
                while (j <= 4) {
                    System.out.print(((i + j) % 3) + " ");
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 17. Row Cumulative Sum
        // Expected Output:
        // 1
        // 1 3
        // 1 3 6
        // 1 3 6 10
        System.out.println("\n--- 17: Row Cumulative Sum ---");
        {
            int i = 1;
            while (i <= 4) {
                int sum = 0;
                int j = 1;
                while (j <= i) {
                    sum += j;
                    System.out.print(sum + " ");
                    j++;
                }
                System.out.println();
                i++;
            }
        }

        // 18. Subtotal & Grand Total Accumulator
        // Expected Output:
        // i = 1, subTotal = 3, grandTotal = 3
        // i = 2, subTotal = 6, grandTotal = 9
        // i = 3, subTotal = 9, grandTotal = 18
        System.out.println("\n--- 18: Subtotal & Grand Total ---");
        {
            int grandTotal = 0;
            int i = 1;
            while (i <= 3) {
                int subTotal = 0;
                int j = 1;
                while (j <= 3) {
                    subTotal += i;
                    j++;
                }
                grandTotal += subTotal;
                System.out.println("i = " + i + ", subTotal = " + subTotal + ", grandTotal = " + grandTotal);
                i++;
            }
        }

        // 19. Sequential Inner While Loops (Two inner loops in one outer loop)
        // Expected Output:
        // 1234512345 (printed on 3 rows)
        System.out.println("\n--- 19: Sequential Inner Loops ---");
        {
            int i = 1;
            while (i <= 3) {
                int j = 1;
                while (j <= 5) {
                    System.out.print(j);
                    j++;
                }
                int k = 1;
                while (k <= 5) {
                    System.out.print(k);
                    k++;
                }
                System.out.println();
                i++;
            }
        }

        // 20. Triple Nested While Loop (3D Combinations)
        // Expected Output:
        // 111 112 121 122
        // 211 212 221 222
        System.out.println("\n--- 20: Triple Nested While (3D) ---");
        {
            int i = 1;
            while (i <= 2) {
                int j = 1;
                while (j <= 2) {
                    int k = 1;
                    while (k <= 2) {
                        System.out.print(i + "" + j + "" + k + " ");
                        k++;
                    }
                    j++;
                }
                System.out.println();
                i++;
            }
        }
    }
}
