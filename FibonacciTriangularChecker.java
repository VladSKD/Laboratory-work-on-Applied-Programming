import java.math.BigInteger;
import java.util.Scanner;

class FibonacciNumber {
    private int index;
    private BigInteger value;

    public FibonacciNumber(int index, BigInteger value) {
        this.index = index;
        this.value = value;
    }

    public int getIndex() {
        return index;
    }

    public BigInteger getValue() {
        return value;
    }

    public boolean isTriangular() {
        // Формула: x = 8n + 1 
        BigInteger eight = BigInteger.valueOf(8);
        BigInteger one = BigInteger.ONE;
        BigInteger x = value.multiply(eight).add(one);

        BigInteger sqrt = sqrt(x);
        return sqrt.multiply(sqrt).equals(x);
    }

    // Метод для знаходження квадратного кореня з BigInteger
    private static BigInteger sqrt(BigInteger x) {
        BigInteger right = x, left = BigInteger.ZERO, mid;
        while (right.compareTo(left) > 0) {
            mid = left.add(right).shiftRight(1); 
            if (mid.multiply(mid).compareTo(x) <= 0) {
                left = mid.add(BigInteger.ONE);
            } else {
                right = mid;
            }
        }
        return left.subtract(BigInteger.ONE);
    }
}

public class FibonacciTriangularChecker {

    public static BigInteger calculateFibonacci(int n) {
        if (n == 0 || n == 1) return BigInteger.ONE;
        BigInteger a = BigInteger.ONE;
        BigInteger b = BigInteger.ONE;
        BigInteger result = BigInteger.ZERO;
        for (int i = 2; i <= n; i++) {
            result = a.add(b);
            a = b;
            b = result;
        }
        return result;
    }

    public static void main(String[] args) {
        int M;

        if (args.length > 0) {
            try {
                M = Integer.parseInt(args[0]);
                if (M <= 0) {
                    System.out.println("Помилка: число повинно бути бiльше за 0.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: аргумент повинен бути цiлим числом.");
                return;
            }
        } else {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.print("Введiть кiлькiсть перших чисел Фiбоначчi (M > 0): ");
                if (scanner.hasNextInt()) {
                    M = scanner.nextInt();
                    if (M > 0) {
                        break;
                    } else {
                        System.out.println("Помилка: число повинно бути бiльше за 0.");
                    }
                } else {
                    System.out.println("Помилка: введено не цiле число.");
                    scanner.next(); 
                }
            }
            scanner.close();
        }

        FibonacciNumber[] fibonacciNumbers = new FibonacciNumber[M];

        for (int i = 0; i < M; i++) {
            BigInteger value = calculateFibonacci(i);
            fibonacciNumbers[i] = new FibonacciNumber(i, value);
        }

        System.out.println("\nПершi " + M + " чисел Фiбоначчi:");
        for (FibonacciNumber number : fibonacciNumbers) {
            System.out.println("F(" + number.getIndex() + ") = " + number.getValue());
        }

        System.out.println("\nЧисла Фiбоначчi, що є трикутними:");
        boolean foundTriangular = false;
        for (FibonacciNumber number : fibonacciNumbers) {
            if (number.isTriangular()) {
                System.out.println("F(" + number.getIndex() + ") = " + number.getValue());
                foundTriangular = true;
            }
        }
        if (!foundTriangular) {
            System.out.println("Трикутних чисел серед перших " + M + " чисел Фiбоначчi не знайдено.");
        }
    }
}
