import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Kelas GarisMenang menampilkan garis tebal di atas 3 simbol yang menang.
 * Objek ini dibuat oleh kelas Papan setelah terdeteksi kemenangan.
 */
public class GarisMenang extends Actor
{
    /**
     * Konstruktor untuk GarisMenang.
     * @param tipe Tipe kemenangan (1=Horizontal, 2=Vertikal, 3=Diagonal Utama, 4=Diagonal Sekunder)
     */
    public GarisMenang(int tipe)
    {
        GreenfootImage img;
        int panjang = 600; // Panjang World
        int lebar = 15; // Ketebalan garis
        
        // Untuk Diagonal, kita perlu gambar yang lebih panjang dari 600, 
        // tetapi kita akan menggunakan panjang diagonal World (sekitar 848) 
        // dan menyesuaikan rotasinya secara manual di Papan.java
        if (tipe == 3 || tipe == 4) {
            // Menggunakan panjang yang lebih akurat untuk diagonal penuh 600x600
            // Jika World 600x600, diagonalnya adalah sekitar 848 pixel.
            panjang = 850; 
        }
        
        // Buat gambar garis
        img = new GreenfootImage(panjang, lebar);
        img.setColor(Color.RED); // Warna garis
        img.fill();
        
        setImage(img);
    }
    
    public void act() {
        // Tidak ada logika act yang diperlukan
    }
}