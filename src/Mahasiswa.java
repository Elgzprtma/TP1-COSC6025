public class Mahasiswa {

    String nama;
    String nim;
    String jurusan;
    private Double ipk;

    public Mahasiswa(String nama, String nim, String jurusan, Double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public Double getIpk() {
        return ipk;
    }
    public void setIpk(Double ipk) {
        this.ipk = ipk;
    }
    public void updateIpk(Double ipkBaru) {
        this.ipk = ipkBaru;

    }

    public String cekKelulusan() {
        if (ipk >= 3.00){
            return "Lulus";
        }
        else {
            return "Belum Lulus";
        }
    }

    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + ipk);
        System.out.println("Status: " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
        System.out.println();
    }
}
