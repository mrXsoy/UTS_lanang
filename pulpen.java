public class pulpen {
  private String nama;
  private String jenispulpen;
  private int ukuran;
  
  public pulpen(String nama, String jenispulpen, int ukuran) {
    this.nama = nama;
    this.jenispulpen = jenispulpen;
    this.ukuran = ukuran;
  }
  public String getNama() {
    return nama;
  }
  public String getJenispulpen() {
    return jenispulpen;
  }
  public int getUkuran() {
    return ukuran;
  }
}