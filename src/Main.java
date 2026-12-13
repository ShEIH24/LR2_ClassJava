public class Main {
    public static void main(String[] args) {
        // проверка работы счёта
        Account acc = new Account("40817810", 1000);
        acc.deposit(500);
        acc.withdraw(300);
        System.out.println(acc);

        // проверка работы матриц
        Matrix a = new Matrix(new double[][]{{1, 2}, {3, 4}});
        Matrix b = new Matrix(new double[][]{{5, 6}, {7, 8}});

        System.out.println("Сумма:");
        System.out.print(a.add(b));

        System.out.println("Произведение:");
        System.out.print(a.multiply(b));
    }
}