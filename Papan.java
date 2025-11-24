import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Kelas Papan (World) - Versi Final Sederhana.
 * Mengelola Menu Awal (Tombol START) dan Logika permainan Tic-Tac-Toe.
 * Mode default permainan adalah Lawan Komputer.
 */
public class Papan extends World
{
    // Konstanta dan Variabel Permainan
    private final int UKURAN_GRID = 3;
    private int[][] papanData = new int[UKURAN_GRID][UKURAN_GRID];
    private int giliranPemain = 1; // 1 = X, 2 = O
    private String statusPermainan = "Giliran X";
    private TeksStatus teksStatus;
    private boolean modeAI = true; 
    private boolean gameSelesai = false;
    
    // Konstanta Pergeseran World (50 pixel di atas dan 50 pixel di bawah)
    private final int OFFSET_Y = 50; 
    
    // Variabel untuk melacak apakah World sedang dalam mode Menu
    private boolean isMenu = true; 

    /**
     * Konstruktor 1: Dipanggil saat Greenfoot dimulai (Mode Menu Awal).
     */
    public Papan()
    {
        // Panggil konstruktor utama dengan false untuk menampilkan menu
        this(false); 
    }
    
    /**
     * Konstruktor 2: Dipanggil saat permainan dimulai (Mode Permainan).
     */
    public Papan(boolean aiModeSelected)
    {    
        // UKURAN WORLD DIBESARKAN MENJADI 600x700 UNTUK RUANG UI DI ATAS/BAWAH
        super(600, 700, 1); 
        
        // Atur Paint Order untuk memastikan semua Aktor terlihat
        setPaintOrder(TombolStart.class, TeksStatus.class, TombolReset.class, X.class, O.class, GarisMenang.class, Sel.class);
        
        // Atur warna latar belakang default
        setBackground(new GreenfootImage(600, 700));
        getBackground().setColor(new Color(245, 245, 245));
        getBackground().fill();
        
        // Cek apakah World harus menampilkan menu atau memulai game
        if (getObjects(TombolStart.class).isEmpty() && aiModeSelected == false) {
             // Tampilkan menu jika dipanggil pertama kali
             this.isMenu = true;
             tampilkanMenu();
        } else {
            // Inisialisasi permainan
            this.modeAI = aiModeSelected;
            this.isMenu = false;
            
            inisialisasiPapan();
            
            // Tentukan status awal 
            statusPermainan = "Giliran X (Anda)";
            
            // Tambahkan elemen UI Game DI LUAR KOTAK 3x3 (di area header/footer)
            
            // 1. Tombol Reset di atas papan (Y=25, header)
            // DIGESER KE X=520 (TEPI KANAN AMAN)
            addObject(new TombolReset(this), 520, 25);
            
            // 2. Teks Status di atas papan (Y=25, header)
            teksStatus = new TeksStatus(statusPermainan);
            // POSISI TEKS DI X=200
            addObject(teksStatus, 200, 25); 
            
            // 3. Teks Mode Komputer di bawah papan (DIHAPUS SESUAI PERMINTAAN)
            
        }
    }
    
    /**
     * Menampilkan menu start sederhana dengan efek cahaya (glow).
     */
    private void tampilkanMenu() {
        // Ganti latar belakang untuk Menu
        GreenfootImage bg = getBackground();
        bg.setColor(new Color(50, 50, 50)); // Latar belakang gelap untuk menu
        bg.fill();
        bg.setFont(new Font("Arial", true, false, 50));
        
        // Pusat World adalah 300, 350
        int startX = 150;
        int startY = 150; // Posisi judul di tengah atas
        
        // --- EFEK CAHAYA BIRU (GLOW) ---
        Color blueGlow = new Color(100, 200, 255, 100); 
        
        for (int i = 1; i <= 3; i++) {
            bg.setColor(blueGlow);
            bg.drawString("TIC-TAC-TOE", startX - i, startY - i);
            bg.drawString("TIC-TAC-TOE", startX + i, startY - i);
            bg.drawString("TIC-TAC-TOE", startX - i, startY + i);
            bg.drawString("TIC-TAC-TOE", startX + i, startY + i);
        }
        
        // --- TEKS UTAMA ---
        bg.setColor(Color.WHITE);
        bg.drawString("TIC-TAC-TOE", startX, startY);
        
        // Tambahkan tombol START (di tengah-tengah)
        addObject(new TombolStart(), 300, 350); 
    }
    
    /**
     * Metode Act dipanggil berulang kali.
     */
    public void act() {
        if (isMenu) {
            return;
        } 

        // Jalankan logika AI
        if (modeAI && giliranPemain == 2 && !gameSelesai) {
            Greenfoot.delay(20); 
            langkahKomputer();
        }
    }
    
    // --- LOGIKA PERMAINAN ---
    
    private void inisialisasiPapan() {
        int ukuranSel = getWidth() / UKURAN_GRID; // 200
        
        for (int x = 0; x < UKURAN_GRID; x++) {
            for (int y = 0; y < UKURAN_GRID; y++) {
                papanData[x][y] = 0; 
                int selX = x * ukuranSel + ukuranSel / 2;
                // PAPAN DILETAKKAN DI TENGAH DENGAN PERGESERAN KE BAWAH SEBESAR OFFSET_Y
                int selY = y * ukuranSel + ukuranSel / 2 + OFFSET_Y; 
                addObject(new Sel(x, y, this), selX, selY);
            }
        }
        gameSelesai = false;
    }
    
    public void buatLangkah(int gridX, int gridY, Sel sel) {
        if (gameSelesai || papanData[gridX][gridY] != 0 || (modeAI && giliranPemain == 2)) {
            return;
        }
        
        Suara.playKlik(); // BARIS INI HARUS AKTIF
        lakukanLangkah(gridX, gridY, sel);
    }
    
    private void lakukanLangkah(int gridX, int gridY, Sel sel) {
        papanData[gridX][gridY] = giliranPemain;
        Actor tanda = (giliranPemain == 1) ? new X() : new O();
        addObject(tanda, sel.getX(), sel.getY());
            
        int[] result = cekMenang(giliranPemain);
        if (result != null) {
            gameSelesai = true;
            statusPermainan = (giliranPemain == 1 ? "X Menang!" : "O Menang!");
            teksStatus.setText(statusPermainan);
            Suara.playMenang(); // BARIS INI HARUS AKTIF
            tampilkanGarisMenang(result[0], result[1], result[2]);
            return;
        }
            
        if (cekSeri()) {
            gameSelesai = true;
            statusPermainan = "Seri!";
            teksStatus.setText(statusPermainan);
            return;
        }
            
        giliranPemain = (giliranPemain == 1) ? 2 : 1;
        
        // Pesan status
        if (modeAI) {
            // TEKS LENGKAP DIPERTAHANKAN
            statusPermainan = (giliranPemain == 1) ? "Giliran X (Anda)" : "Giliran O (Komputer)";
        } else {
            statusPermainan = (giliranPemain == 1) ? "Giliran X" : "Giliran O";
        }
        teksStatus.setText(statusPermainan);
    }
    
    private void langkahKomputer() {
        // Logika sederhana: cari sel kosong secara acak
        int emptyCount = 0;
        for (int x = 0; x < UKURAN_GRID; x++) {
            for (int y = 0; y < UKURAN_GRID; y++) {
                if (papanData[x][y] == 0) emptyCount++;
            }
        }
        
        if (emptyCount == 0) return;
        
        int randomMove = Greenfoot.getRandomNumber(emptyCount);
        int currentCount = 0;
        
        for (int x = 0; x < UKURAN_GRID; x++) {
            for (int y = 0; y < UKURAN_GRID; y++) {
                if (papanData[x][y] == 0) {
                    if (currentCount == randomMove) {
                        int worldX = x * (getWidth() / UKURAN_GRID) + (getWidth() / UKURAN_GRID) / 2;
                        int worldY = y * (getHeight() / UKURAN_GRID) + (getHeight() / UKURAN_GRID) / 2 + OFFSET_Y; // Tambah OFFSET_Y
                        Sel sel = (Sel)getObjectsAt(worldX, worldY, Sel.class).get(0);
                        
                        lakukanLangkah(x, y, sel);
                        return;
                    }
                    currentCount++;
                }
            }
        }
    }
    
    private int[] cekMenang(int pemain) {
        // Horizontal
        for (int i = 0; i < UKURAN_GRID; i++) {
            if (papanData[0][i] == pemain && papanData[1][i] == pemain && papanData[2][i] == pemain) return new int[]{1, i, 0}; 
        }
        
        // Vertikal
        for (int i = 0; i < UKURAN_GRID; i++) {
            if (papanData[i][0] == pemain && papanData[i][1] == pemain && papanData[i][2] == pemain) return new int[]{2, i, 0}; 
        }
        
        // Diagonal Utama (0,0)-(2,2)
        if (papanData[0][0] == pemain && papanData[1][1] == pemain && papanData[2][2] == pemain) return new int[]{3, 0, 0};
        
        // Diagonal Sekunder (2,0)-(0,2)
        if (papanData[2][0] == pemain && papanData[1][1] == pemain && papanData[0][2] == pemain) return new int[]{4, 0, 0};
        
        return null;
    }
    
    private void tampilkanGarisMenang(int tipe, int index, int ignored) {
        int selSize = getWidth() / UKURAN_GRID; // 200
        int x = 0, y = 0, rotasi = 0;
        
        // Posisi tengah papan yang bergeser
        int pusatY = 300 + OFFSET_Y; 

        if (tipe == 1) { // Horizontal
            x = 300; y = index * selSize + selSize / 2 + OFFSET_Y; rotasi = 0; 
        } else if (tipe == 2) { // Vertikal
            x = index * selSize + selSize / 2; y = pusatY; rotasi = 90; 
        } else if (tipe == 3) { // Diagonal Utama
            x = 300; y = pusatY; rotasi = 45; 
        } else if (tipe == 4) { // Diagonal Sekunder
            x = 300; y = pusatY; rotasi = -45; 
        }
        
        GarisMenang garis = new GarisMenang(tipe);
        addObject(garis, x, y);
        garis.setRotation(rotasi);
    }

    private boolean cekSeri() {
        for (int x = 0; x < UKURAN_GRID; x++) {
            for (int y = 0; y < UKURAN_GRID; y++) {
                if (papanData[x][y] == 0) return false;
            }
        }
        return true;
    }
    
    public void resetPapan() {
        removeObjects(getObjects(X.class));
        removeObjects(getObjects(O.class));
        removeObjects(getObjects(Sel.class));
        removeObjects(getObjects(GarisMenang.class));

        giliranPemain = 1;
        statusPermainan = (modeAI ? "Giliran X (Anda)" : "Giliran X");
        teksStatus.setText(statusPermainan);
        gameSelesai = false;
        
        inisialisasiPapan();
    }
}