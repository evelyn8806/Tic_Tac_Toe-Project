import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Tombol interaktif yang memulai permainan ketika diklik.
 * Permainan akan dimulai dalam mode Lawan Komputer (AI) secara default.
 */
public class TombolStart extends Actor
{
    /**
     * Konstruktor untuk TombolStart.
     */
    public TombolStart()
    {
        // Membuat gambar tombol "START"
        GreenfootImage img = new GreenfootImage("START", 40, Color.WHITE, new Color(100, 150, 255));
        img.scale(200, 60);
        setImage(img);
    }
    
    /**
     * Dipanggil saat tombol diklik.
     */
    public void act()
    {
        // Pengecekan klik yang paling sederhana dan paling stabil
        if (Greenfoot.mouseClicked(this)) {
            // Suara.playKlik(); 
            
            World world = getWorld();
            // Hapus semua objek menu dari World saat ini
            world.removeObjects(world.getObjects(Actor.class));
            
            Greenfoot.delay(1); 

            // Mulai permainan. True = Lawan Komputer (AI)
            Greenfoot.setWorld(new Papan(true));
        }
    }
}