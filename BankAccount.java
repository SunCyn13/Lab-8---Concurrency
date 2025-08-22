/**
 * สร้าง BankAccount ที่ Thread-Safe
 * สร้างเทรด 2 ตัวสำหรับ ฝากเงิน-ถอนเงิน แต่ละตัวจะฝากเงิน 1 บาท เป็นจำนวน 10,000 ครั้ง
 * ถ้ามี Depositor 2 ตัว และ Withdrawer 2 ตัว ยอดเงินสุดท้ายควรจะเป็น 0
 */

public class BankAccount{
    private int balance = 0 ;

    public synchronized void deposit(int amount){
    balance += amount;
    }

    public synchronized void withdraw(int amount){
    balance -= amount;
    }

    public synchronized int getBalance() {
    return balance;
    }
}