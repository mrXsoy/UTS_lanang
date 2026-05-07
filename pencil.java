public class pencil {
  private String nama;
  private String jenispencil;
  private int ukuran;

  public pencil(String nama, String jenispencil, int ukuran) {
    this.nama = nama;
    this.jenispencil = jenispencil;
    this.ukuran = ukuran;
  }

  public String getNama() {
    return nama;
  }

  public String getJenispencil() {
    return jenispencil;
  }

  public int getUkuran() {
    return ukuran;
  }
}