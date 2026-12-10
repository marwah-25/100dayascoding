public class day100soal1 {
    void tampilkanBiodata(String nama, int umur) {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
    }

    public static void main(String[] args) {
        day100soal1 objek = new day100soal1();
        String nama = "Andi";
        int umur = 20;

        objek.tampilkanBiodata(nama, umur);
    }
}
