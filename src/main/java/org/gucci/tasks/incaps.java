package org.gucci.tasks;

public class incaps {
    public static void main(String[] args) {
        PiggyBank bank = new PiggyBank();
        bank.putMoney(100); // положили 100
        System.out.println("В копилке: " + bank.getMoney()); // В копилке: 100

        bank.putMoney(-500); // ❌ нельзя положить отрицательное число
        System.out.println("В копилке: " + bank.getMoney());
        // В копилке: 100
        //bank.putMoney(
       // System.out.println(bank.money);
    }
}

class PiggyBank {
    private int money; // спрятали деньги

    public void putMoney(int amount) {
        if (amount > 0) {
            money += amount;
        } else {
            System.out.println("Нельзя положить отрицательные деньги!");
        }
    }

    public int getMoney() {
        return money;
    }
}