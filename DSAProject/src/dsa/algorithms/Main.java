
package dsa.algorithms;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import javax.swing.JFileChooser;

public class Main {
    public static void main(String[] args) {
        Algorithms algo = new Algorithms();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            int[] arr = null;

            // Ask user for input method
            System.out.println("Choose input method:\n1. Manual input\n2. Load from file");
            int inputChoice = getIntInput(scanner);

            if (inputChoice == 2) {
                arr = loadArrayFromFile();
                if (arr == null) {
                    System.out.println("Failed to load file. Try again.");
                    continue;
                }
            } else {
                arr = manualArrayInput(scanner);
            }

            // Choose algorithm
            System.out.println("Choose algorithm:\n1. Linear Search\n2. Binary Search\n3. Jump Search\n4. Interpolation Search\n5. Exponential Search\n6. Fibonacci Search\n7. Ternary Search\n8. Sentinel Search");
            int choice = getIntInput(scanner);

            switch (choice) {
                case 1: {
                    System.out.println("Enter value to search:");
                    int key1 = getIntInput(scanner);

                    long startTime = System.nanoTime();
                    int result1 = algo.linearSearch(arr, key1);
                    long endTime = System.nanoTime();

                    System.out.println(result1 != -1 ? "Found at index " + result1 : "Not found");
                    System.out.println("Complexity: " + algo.getLinearSearchComplexity());
                    System.out.println("Execution Time: " + (endTime - startTime) + " ns");
                    break;
                }
                case 2: {
                    Arrays.sort(arr);
                    System.out.println("Enter value to search:");
                    int key2 = getIntInput(scanner);

                    long startTime = System.nanoTime();
                    int result2 = algo.binarySearch(arr, key2);
                    long endTime = System.nanoTime();

                    System.out.println(result2 != -1 ? "Found at index " + result2 : "Not found");
                    System.out.println("Complexity: " + algo.getBinarySearchComplexity());
                    System.out.println("Execution Time: " + (endTime - startTime) + " ns");
                    break;
                }
                case 3: {
                    System.out.println("Enter value to search:");
                    int key3 = getIntInput(scanner);

                    long startTime = System.nanoTime();
                    int result3 = algo.jumpSearch(arr, key3);
                    long endTime = System.nanoTime();

                    System.out.println(result3 != -1 ? "Found at index " + result3 : "Not found");
                    System.out.println("Complexity: " + algo.getJumpSearchComplexity());
                    System.out.println("Execution Time: " + (endTime - startTime) + " ns");
                    break;
                }
                    case 4: {
                    System.out.println("Enter value to search:");
                    int key4 = getIntInput(scanner);

                    long startTime = System.nanoTime();
                    int result4 = algo.interpolationSearch(arr, key4);
                    long endTime = System.nanoTime();

                    System.out.println(result4 != -1 ? "Found at index " + result4 : "Not found");
                    System.out.println("Complexity: " + algo.getInterpolationSearchComplexity());
                    System.out.println("Execution Time: " + (endTime - startTime) + " ns");
                    break;
                }
                    case 5: {
                    System.out.println("Enter value to search:");
                    int key5 = getIntInput(scanner);

                    long startTime = System.nanoTime();
                    int result5 = algo.exponentialSearch(arr, key5);
                    long endTime = System.nanoTime();

                    System.out.println(result5 != -1 ? "Found at index " + result5 : "Not found");
                    System.out.println("Complexity: " + algo.getExponentialSearchComplexity());
                    System.out.println("Execution Time: " + (endTime - startTime) + " ns");
                    break;
                }
                case 6: {
                    System.out.println("Enter value to search:");
                    int key6 = getIntInput(scanner);

                    long startTime = System.nanoTime();
                    int result6 = algo.fibonacciSearch(arr, key6);
                    long endTime = System.nanoTime();

                    System.out.println(result6 != -1 ? "Found at index " + result6 : "Not found");
                    System.out.println("Complexity: " + algo.getFibonacciSearchComplexity());
                    System.out.println("Execution Time: " + (endTime - startTime) + " ns");
                    break;
                }
                case 7: {
                    System.out.println("Enter value to search:");
                    int key7 = getIntInput(scanner);

                    long startTime = System.nanoTime();
                    int result7 = algo.ternarySearch(arr, key7);
                    long endTime = System.nanoTime();

                    System.out.println(result7 != -1 ? "Found at index " + result7 : "Not found");
                    System.out.println("Complexity: " + algo.getTernarySearchComplexity());
                    System.out.println("Execution Time: " + (endTime - startTime) + " ns");
                    break;
                }
                    case 8: {
                    System.out.println("Enter value to search:");
                    int key8 = getIntInput(scanner);

                    long startTime = System.nanoTime();
                    int result8 = algo.jumpSearch(arr, key8);
                    long endTime = System.nanoTime();

                    System.out.println(result8 != -1 ? "Found at index " + result8 : "Not found");
                    System.out.println("Complexity: " + algo.getJumpSearchComplexity());
                    System.out.println("Execution Time: " + (endTime - startTime) + " ns");
                    break;
                }
                default:
                    System.out.println("Invalid choice");
            }

            // Ask to continue
            System.out.println("Do you want to perform another operation? (yes/no)");
            String again = scanner.next().trim().toLowerCase();
            if (!again.equals("yes")) break;
        }

        scanner.close();
    }

    private static int[] manualArrayInput(Scanner scanner) {
        int size = 0;
        while (true) {
            System.out.println("Enter size of array:");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size > 0) break;
                else System.out.println("Size must be positive.");
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next();
            }
        }

        int[] arr = new int[size];
        System.out.println("Enter array elements:");
        for (int i = 0; i < size; i++) {
            while (true) {
                System.out.print("Element " + (i + 1) + ": ");
                if (scanner.hasNextInt()) {
                    arr[i] = scanner.nextInt();
                    break;
                } else {
                    System.out.println("Invalid input. Please enter an integer.");
                    scanner.next();
                }
            }
        }
        return arr;
    }

    private static int[] loadArrayFromFile() {
        JFileChooser fileChooser = new JFileChooser();
        System.out.println("Please select a file containing integers (space or newline separated).");
        int result = fileChooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (Scanner fileScanner = new Scanner(file)) {
                List<Integer> numbers = new ArrayList<>();
                while (fileScanner.hasNext()) {
                    if (fileScanner.hasNextInt()) {
                        numbers.add(fileScanner.nextInt());
                    } else {
                        fileScanner.next(); // skip invalid tokens
                    }
                }
                return numbers.stream().mapToInt(i -> i).toArray();
            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
            }
        }
        return null;
    }

    private static int getIntInput(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
    }

}
