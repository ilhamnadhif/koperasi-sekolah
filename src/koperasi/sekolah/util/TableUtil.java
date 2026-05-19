package koperasi.sekolah.util;

import java.awt.Component;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Helper untuk membangun JTable model yang read-only dan mengambil ID
 * baris terpilih. Dipakai oleh semua panel CRUD agar tidak menulis kode
 * yang sama berulang kali.
 */
public class TableUtil {

    private TableUtil() {
    }

    /** Buat DefaultTableModel kosong yang tidak bisa diedit user. */
    public static DefaultTableModel readOnlyModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    /** Kosongkan isi tabel. Lebih jelas dipakai daripada setRowCount(0). */
    public static void clear(DefaultTableModel model) {
        model.setRowCount(0);
    }

    /**
     * Ambil ID (integer) dari kolom pertama baris yang dipilih user.
     * Jika tidak ada baris yang dipilih, tampilkan pesan dan return -1.
     */
    public static int selectedId(JTable table, Component parent, String message) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(parent, message);
            return -1;
        }
        Object val = table.getModel().getValueAt(row, 0);
        if (val instanceof Number) {
            return ((Number) val).intValue();
        }
        return Integer.parseInt(val.toString());
    }
}
