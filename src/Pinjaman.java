import java.util.ArrayList;

public class Pinjaman {
    private ArrayList<Peminjam> daftarPeminjam = new ArrayList<>();

    public void tambahPeminjam(Peminjam p) {
        daftarPeminjam.add(p);
    }

    public void hitungSemuaAnsuran(boolean[] tepatWaktu) {
        for (int i = 0; i < daftarPeminjam.size(); i++) {
            Peminjam p = daftarPeminjam.get(i);
            System.out.println("Nama: " + p.getNama());
            System.out.println("ID Peminjam: " + p.getIdPeminjam());
            System.out.println("Status: " + p.getStatus());
            System.out.println("Jumlah Pinjaman: Rp " + p.getJumlahPinjaman());
            System.out.println("tenor: " + p.getLamaPinjaman() + " priode");
            System.out.println("Bunga: Rp " + p.hitungBunga());
            System.out.println("Angsuran Pokok: Rp " + p.hitungAnsuranPokok());
            if (p instanceof PeminjamMingguan){
                System.out.println("Angsuran + biaya Admin: Rp " + p.hitungAnsuranPokok(10_000));
            } 

            if (tepatWaktu[i]) {
                if (p instanceof PeminjamMingguan){;
                    p.setRewardBunga(p.getJumlahPinjaman()/100 * 5);
                } else if (p instanceof PeminjamBulanan){
                    p.setRewardBunga(p.getJumlahPinjaman()/100 * 10);
                } else if (p instanceof PeminjamTahunan)
                    p.setRewardBunga(p.getJumlahPinjaman()/100 * 15);

                System.out.println("Reward Bunga: Rp " + p.getRewardBunga());
            } else {
                if (p instanceof PeminjamMingguan){
                    p.setDenda(p.getJumlahPinjaman()/100 * 2);
                } else if (p instanceof PeminjamBulanan){
                    p.setDenda(p.getJumlahPinjaman()/100 * 5);
                } else if (p instanceof PeminjamTahunan)
                    p.setDenda(p.getJumlahPinjaman()/100 * 10);

                System.out.println("denda: Rp " + p.getDenda());
            }

            System.out.println("Denda: Rp " + (tepatWaktu[i] ? "tepat waktu" : "terlambat"));

            System.out.println("Total yang harus dibayar: Rp " + p.hitungTotalBayar(tepatWaktu[i]));
            System.out.println("------------------------------");
        }
    }
}
