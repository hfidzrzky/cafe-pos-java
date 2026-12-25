package com.cafepos.payment;

/**
 * Value object hasil eksekusi pembayaran.
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public class PaymentResult {

    private final boolean success;
    private final String methodName;
    private final long amountDue;
    private final long amountPaid;
    private final long changeAmount;
    private final String referenceCode;
    private final String message;

    public PaymentResult(boolean success, String methodName, long amountDue,
                         long amountPaid, long changeAmount,
                         String referenceCode, String message) {
        this.success = success;
        this.methodName = methodName;
        this.amountDue = amountDue;
        this.amountPaid = amountPaid;
        this.changeAmount = changeAmount;
        this.referenceCode = (referenceCode != null) ? referenceCode : "";
        this.message = (message != null) ? message : "";
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMethodName() {
        return methodName;
    }

    public long getAmountDue() {
        return amountDue;
    }

    public long getAmountPaid() {
        return amountPaid;
    }

    public long getChangeAmount() {
        return changeAmount;
    }

    public String getReferenceCode() {
        return referenceCode;
    }

    public String getMessage() {
        return message;
    }
}
