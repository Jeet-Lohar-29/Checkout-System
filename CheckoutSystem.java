package CheckoutSystem;
interface PaymentProvider {
    boolean pay(double amount);
    void rollback(double amount);
}

class StripeProvider implements PaymentProvider {

    public boolean pay(double amount) {
        System.out.println("Stripe Paid Rs." + amount);
        return true;
    }

    public void rollback(double amount) {
        System.out.println("Stripe Refunded Rs." + amount);
    }
}

class PayPalProvider implements PaymentProvider {

    public boolean pay(double amount) {
        System.out.println("PayPal Paid Rs." + amount);
        return true;
    }

    public void rollback(double amount) {
        System.out.println("PayPal Refunded Rs." + amount);
    }
}

class StoreCreditProvider implements PaymentProvider {

    public boolean pay(double amount) {
        System.out.println("Store Credit Used Rs." + amount);
        return true;
    }

    public void rollback(double amount) {
        System.out.println("Store Credit Restored Rs." + amount);
    }
}

interface FraudCheck {
    boolean verify();
}

class BasicFraudCheck implements FraudCheck {

    public boolean verify() {
        System.out.println("Basic Fraud Check Passed");
        return true;
    }
}

class ThreeDSecureCheck implements FraudCheck {

    public boolean verify() {
        System.out.println("3D Secure Verified");
        return true;
    }
}

class Payment {

    String transactionId;
    PaymentProvider provider;
    double amount;

    Payment(String transactionId, PaymentProvider provider, double amount) {
        this.transactionId = transactionId;
        this.provider = provider;
        this.amount = amount;
    }
}

class Checkout {

    private java.util.List<FraudCheck> checks;

    // Stores completed transaction IDs
    private java.util.Set<String> completedTransactions =
            new java.util.HashSet<String>();

    Checkout(java.util.List<FraudCheck> checks) {
        this.checks = checks;
    }

    public void checkout(java.util.List<Payment> payments) {

        for (FraudCheck check : checks) {
            if (!check.verify()) {
                System.out.println("Fraud Check Failed");
                return;
            }
        }

        java.util.List<Payment> done =
                new java.util.ArrayList<Payment>();

        for (Payment p : payments) {

            // Idempotency Check
            if (completedTransactions.contains(p.transactionId)) {
                System.out.println("Transaction " + p.transactionId +
                        " already processed.");
                continue;
            }

            if (p.provider.pay(p.amount)) {

                completedTransactions.add(p.transactionId);
                done.add(p);

            } else {

                System.out.println("Payment Failed");

                for (Payment pay : done) {
                    pay.provider.rollback(pay.amount);
                }

                return;
            }
        }

        System.out.println("Order Placed Successfully");
    }
}

public class CheckoutSystem {

    public static void main(String[] args) {

        java.util.List<FraudCheck> checks =
                new java.util.ArrayList<>();

        checks.add(new BasicFraudCheck());
        checks.add(new ThreeDSecureCheck());

        Checkout checkout = new Checkout(checks);

        java.util.List<Payment> payments =
                new java.util.ArrayList<>();

        payments.add(
                new Payment(
                        "TXN001",
                        new StoreCreditProvider(),
                        30
                )
        );

        payments.add(
                new Payment(
                        "TXN002",
                        new StripeProvider(),
                        70
                )
        );

        checkout.checkout(payments);

        System.out.println();

        // Calling again with same transaction IDs
        checkout.checkout(payments);
    }
}