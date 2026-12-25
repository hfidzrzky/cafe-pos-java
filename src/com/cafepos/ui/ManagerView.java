package com.cafepos.ui;

import com.cafepos.service.MenuService;
import com.cafepos.service.ReportService;

/**
 * Antarmuka Manager: CRUD menu, restock, dan ringkasan laporan penjualan.
 * Ownership: Anggota 6 (UI Layer, QA & UML).
 */
public class ManagerView {

    private final MenuService menuService;
    private final ReportService reportService;
    private final InputHelper inputHelper;

    public ManagerView(MenuService menuService, ReportService reportService, InputHelper inputHelper) {
        this.menuService = menuService;
        this.reportService = reportService;
        this.inputHelper = inputHelper;
    }

    public void show() {
        // TODO - Anggota 6: implement alur menu manager & laporan berbasis Console CLI
        throw new UnsupportedOperationException("TODO - Anggota 6: implement ManagerView.show()");
    }

    protected MenuService getMenuService() {
        return menuService;
    }

    protected ReportService getReportService() {
        return reportService;
    }

    protected InputHelper getInputHelper() {
        return inputHelper;
    }
}
