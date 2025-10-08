public class PeminjamTahunan extends Peminjam{
    public PeminjamTahunan(String nama, String idPeminjam, double jumlahPinjaman, int lamaPinjaman) {
        super(nama, idPeminjam, "Tahunan", jumlahPinjaman, lamaPinjaman);
    }
    
    @Override
    public double hitungAnsuranPokok(){
        // berfungsi untuk membagi jumlah pinjaman dengan durasi tenor
        return  getJumlahPinjaman() / getLamaPinjaman();
    }
    @Override
    public double hitungBunga(){
        // berfungsi untuk menghitung bunga berdasarka jumlah pinjaman dan ketentuan tenor 
        return getJumlahPinjaman()/100 * 2;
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
