public class produk {
  private String nama;
  private String jenisProduk;
  
  public produk(String nama, String jenisProduk, int ukuran) {
    this.nama = nama;
    this.jenisProduk = jenisProduk;
  }
  public String getNama() {
    return nama;
  }
  public String getJenisProduk() {
    return jenisProduk;
  }
}