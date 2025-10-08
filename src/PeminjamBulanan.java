public class PeminjamBulanan extends Peminjam{
    public PeminjamBulanan(String nama, String idPeminjam, double jumlahPinjaman, int lamaPinjaman) {
        super(nama, idPeminjam, "Bulanan", jumlahPinjaman, lamaPinjaman);
    }
    
    @Override
    public double hitungAnsuranPokok(){
        // berfungsi untuk membagi jumlah pinjaman dengan durasi tenor
        return  getJumlahPinjaman() / getLamaPinjaman();
    }
    @Override
    public double hitungBunga(){
        // berfungsi untuk menghitung bunga berdasarka jumlah pinjaman dan ketentuan tenor 
        return getJumlahPinjaman()/100 * 1;
    }
    @Override
    public double hitungTotalBayar(boolean tepatWaktu){
        // berfungsi untuk menghitung total angsuran dengan mempertimbangkan reward atau denda.
        double hasil = hitungAnsuranPokok() * getLamaPinjaman();   
        if (tepatWaktu) {
            hasil -=  getRewardBunga();
        } else {
            hasil += getDenda();
        }

        hasil += hitungBunga();        
        return hasil;
    }
    
}
