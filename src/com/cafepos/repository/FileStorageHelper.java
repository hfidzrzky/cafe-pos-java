package com.cafepos.repository;

import java.nio.file.Path;
import java.util.List;

/**
 * Helper baca/tulis file CSV lokal UTF-8 dengan escaping delimiter yang aman.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public class FileStorageHelper {

    public List<String[]> readCsv(Path path) {
        // TODO - Anggota 5: baca CSV UTF-8 (abaikan header jika kosong/baris pertama) dengan parsing quote aman
        throw new UnsupportedOperationException("TODO - Anggota 5: implement FileStorageHelper.readCsv()");
    }

    public void writeCsv(Path path, String[] header, List<String[]> rows) {
        // TODO - Anggota 5: tulis CSV UTF-8 lengkap dengan quoting RFC 4180
        throw new UnsupportedOperationException("TODO - Anggota 5: implement FileStorageHelper.writeCsv()");
    }

    public String escapeField(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
