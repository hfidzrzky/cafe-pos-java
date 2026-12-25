package com.cafepos.ui;

import com.cafepos.service.MenuService;
import com.cafepos.service.OrderService;
import com.cafepos.service.ReceiptService;

/**
 * Antarmuka Kasir: katalog menu -> keranjang -> kustomisasi -> promo -> bayar -> struk.
 * Ownership: Anggota 6 (UI Layer, QA & UML).
 */
public class CashierView {

    private final MenuService menuService;
    private final OrderService orderService;
    private final ReceiptService receiptService;
    private final InputHelper inputHelper;

    public CashierView(MenuService menuService, OrderService orderService,
                       ReceiptService receiptService, InputHelper inputHelper) {
        this.menuService = menuService;
        this.orderService = orderService;
        this.receiptService = receiptService;
        this.inputHelper = inputHelper;
    }

    public void show() {
        // TODO - Anggota 6: implement alur transaksi kasir berbasis Console CLI
        throw new UnsupportedOperationException("TODO - Anggota 6: implement CashierView.show()");
    }

    protected MenuService getMenuService() {
        return menuService;
    }

    protected OrderService getOrderService() {
        return orderService;
    }

    protected ReceiptService getReceiptService() {
        return receiptService;
    }

    protected InputHelper getInputHelper() {
        return inputHelper;
    }
}
