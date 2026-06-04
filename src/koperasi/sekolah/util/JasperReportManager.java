package koperasi.sekolah.util;

import java.io.InputStream;
import java.util.Collection;
import java.util.Map;
import javax.swing.JOptionPane;

import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

/**
 * Helper untuk menampilkan laporan menggunakan library JasperReports.
 *
 * Alur kerjanya sederhana:
 *   1. Baca file template laporan (.jrxml) dari dalam project.
 *   2. Compile template tersebut menjadi laporan yang siap diisi data.
 *   3. Isi laporan dengan data (berupa List/Collection objek model).
 *   4. Tampilkan laporan di jendela JasperViewer. Di jendela itu sudah ada
 *      tombol bawaan untuk menyimpan/export laporan ke file (misalnya PDF).
 *
 * Dipakai oleh semua panel Laporan supaya kode pembuatan laporan tidak
 * ditulis berulang-ulang.
 */
public class JasperReportManager {

    private JasperReportManager() {
    }

    static {
        // JasperReports butuh sebuah "compiler" untuk mengcompile file .jrxml
        // saat program berjalan. Kita pilih JRJavacCompiler yang memakai javac
        // bawaan JDK, supaya tidak perlu menambahkan library compiler lain.
        System.setProperty(
                "net.sf.jasperreports.compiler.java",
                "net.sf.jasperreports.engine.design.JRJavacCompiler"
        );
    }

    /**
     * Tampilkan laporan dengan sumber data berupa Collection (List) objek model.
     *
     * Nama field di file .jrxml harus sama dengan nama property getter di objek
     * model. Contoh: field "namaAnggota" pada .jrxml akan mengambil nilai dari
     * method getNamaAnggota() pada objek Anggota.
     *
     * @param reportName nama file laporan tanpa ekstensi (misal "laporan_anggota")
     * @param parameters nilai tambahan untuk laporan (boleh null jika tidak ada)
     * @param data       kumpulan objek model yang akan ditampilkan di laporan
     */
    public static void showReportWithCollection(String reportName, Map<String, Object> parameters, Collection<?> data) {
        try {
            // Cari file template .jrxml di dalam folder src/koperasi/sekolah/reports
            String reportPath = "/koperasi/sekolah/reports/" + reportName + ".jrxml";
            InputStream reportStream = JasperReportManager.class.getResourceAsStream(reportPath);

            if (reportStream == null) {
                JOptionPane.showMessageDialog(null,
                        "Template laporan tidak ditemukan: " + reportPath,
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Compile template .jrxml menjadi objek laporan
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            // Bungkus data (List objek) menjadi sumber data untuk laporan
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(data);

            // Isi laporan dengan data
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            // Tampilkan laporan memakai JasperViewer bawaan.
            // Argumen false = jangan tutup aplikasi saat jendela laporan ditutup.
            JasperViewer viewer = new JasperViewer(jasperPrint, false);
            viewer.setVisible(true);
            // Atur zoom default ke "Fit Page" supaya satu halaman penuh langsung
            // terlihat utuh saat jendela laporan dibuka.
            viewer.setFitPageZoomRatio();

        } catch (JRException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                    "Gagal menampilkan laporan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
