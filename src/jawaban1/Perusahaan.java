package jawaban1;

import java.util.ArrayList;

// Class untuk mengelola karyawan
public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    // Tambah karyawan
    public void tambahKaryawan(Karyawan k) {
        if (cariKaryawan(k.getId()) != null) {
            System.out.println("ID sudah ada!");
            return;
        }
        daftarKaryawan.add(k);
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    // Hapus karyawan
    public void hapusKaryawan(String id) {
        Karyawan k = cariKaryawan(id);
        if (k != null) {
            daftarKaryawan.remove(k);
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    // Ubah posisi
    public void ubahPosisi(String id, String posisiBaru) {
        Karyawan k = cariKaryawan(id);
        if (k != null) {
            k.setPosisi(posisiBaru);
            System.out.println("Posisi berhasil diubah.");
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // Ubah gaji
    public void ubahGaji(String id, double gajiBaru) {
        Karyawan k = cariKaryawan(id);
        if (k != null) {
            k.setGaji(gajiBaru);
            System.out.println("Gaji berhasil diubah.");
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // Cari karyawan
    public Karyawan cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                return k;
            }
        }
        return null;
    }

    // Tampilkan semua
    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Data kosong.");
        } else {
            for (Karyawan k : daftarKaryawan) {
                k.tampilkanData();
            }
        }
    }
}