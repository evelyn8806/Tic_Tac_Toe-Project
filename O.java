import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Kelas O merepresentasikan tanda Pemain O di papan.
 */
public class O extends Actor
{
    public O() {
        // Membuat gambar O sederhana
        GreenfootImage img = new GreenfootImage(150, 150);
        img.setColor(Color.BLUE);
        // Lingkaran luar (border)
        img.drawOval(10, 10, 130, 130);
        // Lingkaran dalam (efek tebal)
        img.drawOval(9, 9, 132, 132);
        
        setImage(img);
    }
    
    public void act()
    {
        // Tidak ada logika act
    }
}