import greenfoot.*;

/**
 * Kelas utilitas statis untuk memutar efek suara.
 * File suara 'click.wav' dan 'win.wav' harus ada di folder 'sounds' proyek Greenfoot.
 */
public class Suara extends Actor
{
    // Nama file suara
    private static final String KLIK_SOUND = "click.wav"; 
    private static final String MENANG_SOUND = "win.wav"; 

    /**
     * Memutar suara saat pemain melakukan klik.
     */
    public static void playKlik() {
        Greenfoot.playSound(KLIK_SOUND); 
    }
    
    /**
     * Memutar suara saat permainan berakhir dengan kemenangan.
     */
    public static void playMenang() {
        Greenfoot.playSound(MENANG_SOUND); 
    }
    
    public void act() {
        // Kelas ini harus mewarisi Actor, tetapi tidak memerlukan logika di sini.
    }
}