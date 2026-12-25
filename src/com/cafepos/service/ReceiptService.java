package com.cafepos.service;

import com.cafepos.discount.DiscountRule;
import com.cafepos.model.order.Order;
import com.cafepos.payment.PaymentResult;

import java.nio.file.Path;

/**
 * Pemformatan dan ekspor struk transaksi ke file .txt di folder receipts/.
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public class ReceiptService {

    private final Path receiptsDir;

    public ReceiptService(Path receiptsDir) {
        this.receiptsDir = receiptsDir;
    }

    public String generateReceiptText(Order order, PaymentResult paymentResult, DiscountRule discountRule) {
        // TODO - Anggota 4: susun struk lengkap (item, kustomisasi, catatan, subtotal, diskon, pajak, total, bayar, kembalian)
        throw new UnsupportedOperationException("TODO - Anggota 4: implement ReceiptService.generateReceiptText()");
    }

    public Path saveReceiptToFile(Order order, String receiptText) {
        // TODO - Anggota 4: pastikan folder receiptsDir ada, lalu simpan ke receipts/<orderId>.txt (UTF-8)
        throw new UnsupportedOperationException("TODO - Anggota 4: implement ReceiptService.saveReceiptToFile()");
    }

    public Path getReceiptsDir() {
        return receiptsDir;
    }
}
