import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Kelas TombolReset memungkinkan pengguna untuk memulai ulang permainan.
 */
public class TombolReset extends Actor
{
    private Papan papan;
    
    /**
     * Konstruktor untuk TombolReset.
     * @param papan Referensi ke World (Papan) induk
     */
    public TombolReset(Papan papan) {
        this.papan = papan;
        
        // Buat tampilan tombol
        GreenfootImage img = new GreenfootImage("RESET", 30, Color.WHITE, new Color(50, 100, 200)); // Teks, Ukuran, Warna Teks, Warna Latar
        img.setTransparency(200);
        img.scale(120, 40);
        setImage(img);
    }
    
    /**
     * Metode Act dipanggil berulang kali. Digunakan untuk mengecek klik.
     */
    public void act()
    {
        // Cek jika tombol ini diklik
        if (Greenfoot.mouseClicked(this)) {
            papan.resetPapan(); // Panggil metode reset di World
        }
    }
}