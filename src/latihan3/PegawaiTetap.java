package latihan3;

public class PegawaiTetap extends Pegawai {
    private double bonusTahunan;

    public PegawaiTetap(String nama, double gajiPokok, double bonusTahunan) {
        super(nama, gajiPokok);
        this.bonusTahunan = bonusTahunan;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Pegawai Tetap: " + nama);
        System.out.printf("Gaji Pokok: Rp %.1f%n", gajiPokok);
        System.out.printf("Bonus Tahunan: Rp %.1f%n", bonusTahunan);
        System.out.printf("Total Gaji: Rp %.1f%n", (gajiPokok + bonusTahunan));
    }
}
