package data.code2025_10_26;

public class code2043_简易银行系统 {
    public static void main(String[] args) {
        var item = new code2043_简易银行系统();
        var itemBank = new Bank(new long[]{10,100,20,50,30});
        itemBank.withdraw(3,10);
        itemBank.transfer(5,1,20);
    }
    static class Bank {
        long[] balance;
        public Bank(long[] balance) {
            this.balance = balance;
        }

        private boolean isTrueAccount(int account){
            return account  <1 || account > balance.length;
        }

        public boolean transfer(int account1, int account2, long money) {
            if(isTrueAccount(account1) || isTrueAccount(account2))return false;
            account1=account1-1;
            account2=account2-1;
            if(balance[account1] < money) {
                return false;
            }
            balance[account1] -= money;
            balance[account2] += money;
            return true;
        }

        public boolean deposit(int account, long money) {
            if(isTrueAccount(account))return false;
            account=account-1;
            balance[account] += money;
            return true;
        }

        public boolean withdraw(int account, long money) {
            if(isTrueAccount(account))return false;
            account=account-1;
            if(balance[account] < money) {
                return false;
            }
            balance[account] -= money;
            return true;
        }
    }
}
