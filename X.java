import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Kelas X merepresentasikan tanda Pemain X di papan.
 */
public class X extends Actor
{
    public X() {
        // Membuat gambar X sederhana
        GreenfootImage img = new GreenfootImage(150, 150);
        img.setColor(Color.RED);
        
        // Garis diagonal 1
        img.drawLine(10, 10, 140, 140);
        img.drawLine(11, 10, 141, 140); // Untuk ketebalan
        
        // Garis diagonal 2
        img.drawLine(140, 10, 10, 140);
        img.drawLine(141, 10, 11, 140); // Untuk ketebalan
        
        setImage(img);
    }
    
    public void act()
    {
        // Tidak ada logika act
    }
}