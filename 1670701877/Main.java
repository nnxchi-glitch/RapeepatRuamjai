package com.learning;

public class Main {
    public static void main(String[] args) {
        // สร้างกระปุกใบแรก
        PiggyBank nongPorjaiBank = new PiggyBank("น้องพอใจ");

        // ดูเงินครั้งแรก
        nongPorjaiBank.showMoney();

        // หยอดเงิน
        nongPorjaiBank.addMoney(20);
        nongPorjaiBank.addMoney(50);

        // ดูเงินอีกครั้ง
        nongPorjaiBank.showMoney();
    }
}
