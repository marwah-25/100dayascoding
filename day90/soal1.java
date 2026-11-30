public class day90soal1 {
    public static void tampilBiodata(String nama, int umur, String jurusan) {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Jurusan: " + jurusan);
    }

    public static void main(String[] args) {
        tampilBiodata("Andi", 20, "Informatika");
        System.out.println();
        tampilBiodata("Citra", 21, "Sistem Informasi");
    }
    
}
