package Encapsulation;

class InsufficientCreditException extends Exception {
    InsufficientCreditException(String message) {
        super(message);
    }
}
class ParkCard {
    private String cardId;
    private double credit;
    ParkCard(String cardId, double credit) {
        this.cardId = cardId;
        this.credit = credit;
    }
    public double getCredit() {
        return credit;
    }
    public void recharge(double amount) {
        if (amount > 0) {
            this.credit = this.credit + amount;
        } else {
            System.out.println("Invalid recharge amount");
        }
    }
    public void deduct(double amount)  throws InsufficientCreditException {
        if (amount <= 0) {
            System.out.println("Invalid deduction amount");
        } else if (amount > credit) {
            throw new InsufficientCreditException(
                    "Insufficient credit");
        } else {
            this.credit = this.credit - amount;
        }
    }
}
public class Basic8 {
    public static void main(String[] args) {
        ParkCard p = new ParkCard("CARD101", 1000);
        System.out.println(p.getCredit());
        p.recharge(500);
        System.out.println(p.getCredit());
        try {
            p.deduct(300);
            System.out.println(p.getCredit());

            p.deduct(2000);
        } catch (InsufficientCreditException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(p.getCredit());
    }
}