import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Kelas Sel merepresentasikan satu kotak di papan Tic-Tac-Toe.
 * Sel bertanggung jawab untuk mendeteksi klik mouse.
 */
public class Sel extends Actor
{
    private Papan papan;
    private int gridX; // Koordinat X pada grid (0-2)
    private int gridY; // Koordinat Y pada grid (0-2)
    
    /**
     * Konstruktor untuk Sel.
     * @param x Koordinat grid X
     * @param y Koordinat grid Y
     * @param papan Referensi ke World (Papan) induk
     */
    public Sel(int x, int y, Papan papan) {
        this.gridX = x;
        this.gridY = y;
        this.papan = papan;
        
        // Gambar tampilan Sel (kotak kosong)
        GreenfootImage img = new GreenfootImage(200, 200); // Ukuran sel di World 600x600/3
        img.setColor(Color.LIGHT_GRAY);
        img.drawRect(0, 0, 199, 199); // Gambar border tipis
        setImage(img);
    }
    
    /**
     * Metode Act dipanggil berulang kali. Digunakan untuk mengecek klik.
     */
    public void act()
    {
        // Cek jika objek Sel ini diklik
        if (Greenfoot.mouseClicked(this)) {
            // Panggil metode buatLangkah di kelas Papan (World)
            papan.buatLangkah(gridX, gridY, this);
        }
    }
}