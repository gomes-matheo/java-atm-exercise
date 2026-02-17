public class Account {
    private String firstname;
    private String lastname;
    private String iban;

    private short pinCode;
    private int balance;

    private boolean isBlocked;

    public Account(String firstname, String lastname, String iban, short pinCode, int balance) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.iban = iban;
        this.pinCode = pinCode;
        this.balance = balance;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getIban() {
        return iban;
    }

    public int getBalance() {
        return balance;
    }

    public short getPinCode() { return pinCode; }

    public boolean getIsBlocked() { return isBlocked; }



    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void setPinCode(short pinCode) { this.pinCode = pinCode; }

    public void setBlocked(boolean isBlocked) { this.isBlocked = isBlocked; }
}