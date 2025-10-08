public class App {
    public static void main(String[] args) throws Exception {
        Peminjam p1 = new PeminjamMingguan("Budi", "M001", 1_000_000, 4);
        Peminjam p2 = new PeminjamBulanan("Siti", "B001", 5_000_000, 12);
        Peminjam p3 = new PeminjamTahunan("Andi", "T001", 20_000_000, 2);
        Peminjam p4 = new PeminjamMingguan("Dewi", "M002", 3_000_000, 6);

        Pinjaman pinjaman = new Pinjaman();
        pinjaman.tambahPeminjam(p1);
        pinjaman.tambahPeminjam(p2);
        pinjaman.tambahPeminjam(p3);
        pinjaman.tambahPeminjam(p4);

        boolean[] tepatWaktu = {true, false, true, false};

        pinjaman.hitungSemuaAnsuran(tepatWaktu);
    }
}
