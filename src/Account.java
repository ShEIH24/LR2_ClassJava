public class Account {
    // номер счёта
    private final String number;
    // текущий баланс
    private double balance;

    public Account(String number, double balance) {
        this.number = number;
        // начальный баланс не может быть отрицательным
        this.balance = Math.max(balance, 0);
    }

    // пополнение счёта на указанную сумму
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        balance += amount;
    }

    // снятие средств со счёта
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        // проверка достаточности средств
        if (amount > balance) {
            throw new IllegalStateException("Недостаточно средств");
        }
        balance -= amount;
    }

    // получение номера счёта
    public String getNumber() {
        return number;
    }

    // получение текущего баланса
    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Счёт " + number + ", баланс: " + balance;
    }
}
