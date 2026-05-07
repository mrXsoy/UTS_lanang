public class buku {
  private String nama;
  private String jenisMerek;
  private int ukuran;

  public buku(String nama, String jenisMerek, int ukuran) {
    this.nama = nama;
    this.jenisMerek = jenisMerek;
    this.ukuran = ukuran;
  }

  public String getNama() {
    return nama;
  }

  public String getJenisMerek() {
    return jenisMerek;
  }

  public int getUkuran() {
    return ukuran;
  }
}