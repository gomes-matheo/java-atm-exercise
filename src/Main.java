import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static boolean authStatus (ArrayList<Account> accountList, String iban) {
        Account account = null;
        for (Account ac : accountList) {
            if (ac.getIban().equals(iban)) {
                account = ac;
            }
        }
        if (account == null) {
            System.err.println("Account not found");
            return false;
        }

        if (!account.getIsBlocked()) {
            int attempts = 1;
            System.out.println("Bienvenue, veuillez entrer votre code à l'abri des regards indiscrets :");
            short pinInput;
            do {
                pinInput = sc.nextShort();
                if (account.getPinCode() != pinInput) {
                    attempts++;
                    System.err.println("Code erroné, il vous reste" + (4 - attempts) + "tentatives.");
                } else {
                    System.out.println("Code bon");
                    return true;
                }
            } while (attempts <= 3);
            System.err.println("Code erroné 3 fois, la carte a été avalée et le compte bloqué");
            account.setBlocked(true);
        } else {
            System.err.println("Compte bloqué, impossible d'accéder à ce compte.");
        }
        return false;
    }

    public static void showBalance(Account accountIban) {

        System.out.println(accountIban.getBalance());
    }

    public static void withdraw(Account accountIban) {
        int maxAuthorized = 500;
        // can't withdraw negative amount nor more than the balance
    }

    public static void deposit(Account accountIban) {

    }

    public static void sendMoney(Account senderIban, String receiverIban) {
        // iban needs to exist
    }

    public static void main(String[] args) {
        ArrayList<Account> accounts = new ArrayList<>();
        accounts.add(new Account("John", "Doe", "FR00 1234 5678 9123 4567 8912 345", (short)1234, 1000));

        String ibanTest = "FR00 1234 5678 9123 4567 8912 345";

        System.out.println("Bonjour, veuillez entrer votre RIB : ");
        sc = new Scanner(System.in);
        String ribInput = sc.nextLine();
        boolean exit = false;
        if (authStatus(accounts, ribInput)) {
            while (!exit){
                System.out.println("Veuillez choisir une action à réaliser en précisant son chiffre dans la liste ci-dessous :");
                System.out.println("1) Consulter son solde");
                System.out.println("2) Retirer de l'argent");
                System.out.println("3) Déposer de l'argent");
                System.out.println("4) Effectuer un virement");
                System.out.println("5) Quitter");
                switch (sc.nextInt()) {
                    case 1 -> System.out.println("Balance is ...");//showBalance(accounts.get(0));
                    case 2 -> System.out.println("You withdrawed ...");//withdraw(accounts.get(0));
                    case 3 -> System.out.println("You deposed ...");//deposit(accounts.get(0));
                    case 4 -> System.out.println("You sent ...");//sendMoney(accounts.get(0), ribInput);
                    case 5 -> exit = true;
                    default -> System.out.println("Saisie incorrecte");
                }
            }
        }
        sc.close();
    }
}