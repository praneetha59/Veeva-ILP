package inheritence;

class Staff {
    String name;
    double basicPay;

    Staff(String name, double basicPay) {
        this.name = name;
        this.basicPay = basicPay;
    }

    public double getPay() {
        return basicPay;
    }
}

class Professor extends Staff {
    double allowance;

    Professor(String name, double basicPay, double allowance) {
        super(name, basicPay);
        this.allowance = allowance;
    }

    @Override
    public double getPay() {
        return basicPay + allowance;
    }
}

class Clerk extends Staff {
    int overtimeHours;
    double rate;

    Clerk(String name, double basicPay, int overtimeHours, double rate) {
        super(name, basicPay);
        this.overtimeHours = overtimeHours;
        this.rate = rate;
    }
    @Override
    public double getPay() {
        return basicPay + (overtimeHours * rate);
    }
}

public class ex4 {
    public static void main(String[] args) {
        Professor p = new Professor("Praneetha", 50000, 10000);
        Clerk c = new Clerk("Santhosh", 30000, 10, 500);

        System.out.println(p.name + ": " + p.getPay());
        System.out.println(c.name + ": " + c.getPay());
    }
}