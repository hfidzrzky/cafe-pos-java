package com.cafepos.ui;

import com.cafepos.config.AppConfig;
import com.cafepos.service.AuthService;

/**
 * Antarmuka login Console CLI (mengarahkan ke CashierView atau ManagerView).
 * Dilarang mengakses repository secara langsung.
 * Ownership: Anggota 6 (UI Layer, QA & UML).
 */
public class LoginView {

    private final AuthService authService;
    private final CashierView cashierView;
    private final ManagerView managerView;
    private final InputHelper inputHelper;

    public LoginView(AuthService authService, CashierView cashierView,
                     ManagerView managerView, InputHelper inputHelper) {
        this.authService = authService;
        this.cashierView = cashierView;
        this.managerView = managerView;
        this.inputHelper = inputHelper;
    }

    public void show() {
        System.out.println("========================================");
        System.out.println("  " + AppConfig.APP_NAME + " v" + AppConfig.APP_VERSION);
        System.out.println("  Scaffold berhasil diinisialisasi.");
        System.out.println("========================================");
        System.out.println("Status: Menunggu implementasi Tahap 2 oleh Anggota 1-6.");
        System.out.println("Panduan lengkap: docs/PRD.md & docs/README.md");
        // TODO - Anggota 6: implement loop login CLI -> arahkan ke cashierView.show() / managerView.show()
    }

    protected AuthService getAuthService() {
        return authService;
    }

    protected CashierView getCashierView() {
        return cashierView;
    }

    protected ManagerView getManagerView() {
        return managerView;
    }

    protected InputHelper getInputHelper() {
        return inputHelper;
    }
}
