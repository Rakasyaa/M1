public class Peminjam {
    private String nama;
    private String idPeminjam;
    private String Status;
    private double jumlahPinjaman;
    private int lamaPinjaman;
    private double bunga;
    private double rewardBunga;
    private double denda;

    public Peminjam(String nama, String idPeminjam, String Status, double jumlahPinjaman, int lamaPinjaman) {
        this.nama = nama;
        this.idPeminjam = idPeminjam;
        this.Status = Status;
        this.jumlahPinjaman = jumlahPinjaman;
        this.lamaPinjaman = lamaPinjaman;
    }

    public double hitungAnsuranPokok(){
        return 1;
    }

    public double hitungAnsuranPokok(double biayaAdmin){
        return hitungAnsuranPokok() + biayaAdmin;
    }

    public double hitungBunga(){
        return 1;
    }

    public double hitungTotalBayar(boolean tepatWaktu){
        return 1;
    }

    public String getNama() {
        return nama;
    }
    public String getIdPeminjam() {
        return idPeminjam;
    }
    public String getStatus() {
        return Status;
    }
    public double getJumlahPinjaman() {
        return jumlahPinjaman;
    }
    public int getLamaPinjaman() {
        return lamaPinjaman;
    }
    public double getBunga() {
        return bunga;
    }
    public double getRewardBunga() {
        return rewardBunga;
    }
    public double getDenda() {
        return denda;
    }

    protected void setRewardBunga(double rewardBunga) {
        this.rewardBunga = rewardBunga;
    }
    protected void setDenda(double denda) {
        this.denda = denda;
    }
}
