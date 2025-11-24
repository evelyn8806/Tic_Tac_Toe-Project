import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Kelas TeksStatus digunakan untuk menampilkan status permainan (Giliran X, X Menang, dll.)
 */
public class TeksStatus extends Actor
{
    private String teks;
    
    /**
     * Konstruktor untuk TeksStatus.
     * @param awalTeks Teks status awal
     */
    public TeksStatus(String awalTeks) {
        this.teks = awalTeks;
        gambarTeks();
    }
    
    /**
     * Memperbarui teks status di layar.
     * @param newTeks Teks status baru
     */
    public void setText(String newTeks) {
        this.teks = newTeks;
        gambarTeks();
    }
    
    /**
     * Membuat ulang gambar Actor berdasarkan teks status saat ini.
     */
    private void gambarTeks() {
        GreenfootImage img = new GreenfootImage(teks, 40, Color.BLACK, new Color(245, 245, 245, 0)); // Teks, Ukuran, Warna Teks, Transparan
        setImage(img);
    }
    
    public void act() {
        // Tidak ada logika act yang diperlukan
    }
}