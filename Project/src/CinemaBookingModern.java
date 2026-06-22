import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class CinemaBookingModern extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);

    ArrayList<String[]> filmList = new ArrayList<>();
    ArrayList<String[]> transaksiList = new ArrayList<>();
    ArrayList<String> selectedSeats = new ArrayList<>();
    ArrayList<String[]> akunList = new ArrayList<>();

    String selectedFilm = "";
    String selectedJam = "";
    int hargaTiket = 35000;

    JLabel totalLabel, kursiLabel, clockLabel;

    Color bg = new Color(10, 12, 20);
    Color card = new Color(25, 28, 42);
    Color dark = new Color(16, 18, 30);
    Color blue = new Color(0, 120, 255);
    Color cyan = new Color(0, 220, 255);
    Color gold = new Color(255, 195, 90);
    Color green = new Color(35, 170, 90);
    Color white = Color.WHITE;

    public CinemaBookingModern() {
        setTitle("Cinema kelompok 9");
        setSize(1200, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        akunList.add(new String[]{"admin", "admin"});
        akunList.add(new String[]{"kasir", "kasir"});

        filmList.add(new String[]{"One Piece", "Adventure", "19:00", "35000", "images/onepiece.jpg"});
        filmList.add(new String[]{"Naruto", "Action", "20:00", "40000", "images/naruto.jpg"});
        filmList.add(new String[]{"Black Clover", "Action", "21:00", "30000", "images/black clover.jpg"});
        filmList.add(new String[]{"Kamen Rider", "Action", "18:00", "35000", "images/kamenrider.jpg"});
        filmList.add(new String[]{"Super Sentai", "Action", "18:00", "35000", "images/supersentai.jpg"});
        filmList.add(new String[]{"Pesta Babi", "Mystery", "18:00", "35000", "images/poster film pesta babi.jpg"});

        mainPanel.add(loginPage(), "login");
        mainPanel.add(registerPage(), "register");
        refreshPages();

        add(mainPanel);
        cardLayout.show(mainPanel, "login");
    }

    JPanel loginPage() {
        JPanel panel = new GradientPanel();
        panel.setLayout(new GridBagLayout());

        JPanel box = new JPanel(new GridLayout(7, 1, 12, 12));
        box.setPreferredSize(new Dimension(420, 440));
        box.setBackground(card);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(gold, 2),
                BorderFactory.createEmptyBorder(35, 40, 35, 40)
        ));

        JLabel title = new JLabel("KELOMPOK 9 CINEMA", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(gold);

        JTextField user = new JTextField();
        user.setBorder(BorderFactory.createTitledBorder("Username"));

        JPasswordField pass = new JPasswordField();
        pass.setBorder(BorderFactory.createTitledBorder("Password"));

        JButton login = button("LOGIN");
        JButton register = button("REGISTER");

        register.addActionListener(e -> cardLayout.show(mainPanel, "register"));

        user.addActionListener(e -> pass.requestFocusInWindow());
        pass.addActionListener(e -> login.doClick());

        login.addActionListener(e -> {
            String u = user.getText();
            String p = new String(pass.getPassword());

            if (cekLogin(u, p)) {
                cardLayout.show(mainPanel, "dashboard");
            } else {
                JOptionPane.showMessageDialog(this, "Username atau password salah!");
            }
        });

        JLabel info = new JLabel("Masukkan username dan password", JLabel.CENTER);
        info.setForeground(Color.LIGHT_GRAY);

        box.add(title);
        box.add(new JLabel(""));
        box.add(user);
        box.add(pass);
        box.add(login);
        box.add(register);
        box.add(info);

        panel.add(box);
        return panel;
    }

    JPanel registerPage() {
    JPanel panel = new GradientPanel();
    panel.setLayout(new GridBagLayout());

    JPanel box = new JPanel(new GridLayout(8, 1, 12, 12));
    box.setPreferredSize(new Dimension(420, 500));
    box.setBackground(card);
    box.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(gold, 2),
            BorderFactory.createEmptyBorder(35, 40, 35, 40)
    ));

    JLabel title = new JLabel("BUAT AKUN BARU", JLabel.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 28));
    title.setForeground(gold);

    JTextField user = new JTextField();
    user.setBorder(BorderFactory.createTitledBorder("Username Baru"));

    JPasswordField pass = new JPasswordField();
    pass.setBorder(BorderFactory.createTitledBorder("Password Baru"));

    JPasswordField confirm = new JPasswordField();
    confirm.setBorder(BorderFactory.createTitledBorder("Konfirmasi Password"));

    JButton daftar = button("DAFTAR");
    JButton kembali = button("KEMBALI LOGIN");

    daftar.addActionListener(e -> {
        String u = user.getText();
        String p = new String(pass.getPassword());
        String c = new String(confirm.getPassword());

        if (u.isEmpty() || p.isEmpty() || c.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua data harus diisi!");
            return;
        }

        if (!p.equals(c)) {
            JOptionPane.showMessageDialog(this, "Password tidak sama!");
            return;
        }

        for (String[] akun : akunList) {
            if (akun[0].equals(u)) {
                JOptionPane.showMessageDialog(this, "Username sudah digunakan!");
                return;
            }
        }

        akunList.add(new String[]{u, p});
        JOptionPane.showMessageDialog(this, "Akun berhasil dibuat!");

        user.setText("");
        pass.setText("");
        confirm.setText("");

        cardLayout.show(mainPanel, "login");
    });

    kembali.addActionListener(e -> cardLayout.show(mainPanel, "login"));

    box.add(title);
    box.add(user);
    box.add(pass);
    box.add(confirm);
    box.add(daftar);
    box.add(kembali);
    box.add(new JLabel(""));

    panel.add(box);
    return panel;
}

boolean cekLogin(String username, String password) {
    for (String[] akun : akunList) {
        if (akun[0].equals(username) && akun[1].equals(password)) {
            return true;
        }
    }
    return false;
}


    JPanel appPage(JPanel content) {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(bg);
        page.add(sidebar(), BorderLayout.WEST);
        page.add(content, BorderLayout.CENTER);
        return page;
    }

    JPanel sidebar() {
        JPanel side = new JPanel(new GridLayout(8, 1, 10, 10));
        side.setPreferredSize(new Dimension(220, 720));
        side.setBackground(dark);
        side.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));

        JLabel logo = new JLabel("<html><center>CINEMA<br>KELOMPOK 9</center></html>", JLabel.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(gold);

        JButton dash = button("DASHBOARD");
        JButton film = button("KELOLA FILM");
        JButton booking = button("PESAN TIKET");
        JButton laporan = button("LAPORAN");
        JButton logout = button("LOGOUT");

        dash.addActionListener(e -> { refreshPages(); cardLayout.show(mainPanel, "dashboard"); });
        film.addActionListener(e -> { refreshPages(); cardLayout.show(mainPanel, "film"); });
        booking.addActionListener(e -> { refreshPages(); cardLayout.show(mainPanel, "booking"); });
        laporan.addActionListener(e -> { refreshPages(); cardLayout.show(mainPanel, "laporan"); });
        logout.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        side.add(logo);
        side.add(new JLabel(""));
        side.add(dash);
        side.add(film);
        side.add(booking);
        side.add(laporan);
        side.add(new JLabel(""));
        side.add(logout);

        return side;
    }

JPanel dashboardContent() {
    JPanel panel = basePanel();

    JPanel header = topHeader("Dashboard");

    JPanel stats = new JPanel(new GridLayout(1, 3, 20, 20));
    stats.setBackground(bg);
    stats.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

    stats.add(statCard("Total Film", String.valueOf(filmList.size())));
    stats.add(statCard("Tiket Terjual", String.valueOf(transaksiList.size())));
    stats.add(statCard("Pendapatan", "Rp" + totalPendapatan()));

    JPanel atas = new JPanel(new BorderLayout());
    atas.setBackground(bg);
    atas.add(header, BorderLayout.NORTH);
    atas.add(stats, BorderLayout.CENTER);

    JPanel movies = new JPanel(new GridLayout(0, 3, 25, 25));
    movies.setBackground(bg);
    movies.setBorder(BorderFactory.createEmptyBorder(20, 30, 40, 30));

    for (String[] f : filmList) {
        movies.add(movieCard(f, true));
    }

    JScrollPane scroll = new JScrollPane(movies);
    scroll.setBorder(null);
    scroll.setBackground(bg);
    scroll.getViewport().setBackground(bg);
    scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    scroll.getVerticalScrollBar().setUnitIncrement(25);

    transparentScroll(scroll);

    panel.add(atas, BorderLayout.NORTH);
    panel.add(scroll, BorderLayout.CENTER);

    return panel;
}

JPanel bookingContent() {
    JPanel panel = basePanel();

    panel.add(topHeader("Pilih Film"), BorderLayout.NORTH);

    JPanel movies = new JPanel(new GridLayout(0, 3, 25, 25));
    movies.setBackground(bg);
    movies.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

    for (String[] f : filmList) {
        movies.add(movieCard(f, true));
    }

    JScrollPane scroll = new JScrollPane(movies);
    scroll.setBorder(null);
    scroll.setBackground(bg);
    scroll.getViewport().setBackground(bg);
    scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    scroll.getVerticalScrollBar().setUnitIncrement(25);

    transparentScroll(scroll);

    panel.add(scroll, BorderLayout.CENTER);

    return panel;
}

    JPanel movieCard(String[] f, boolean withButton) {

        JPanel movie = new JPanel(new BorderLayout());
        movie.setBackground(card);

        movie.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(65, 85, 130), 2),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        cardHoverEffect(movie);

        JLabel poster = posterLabel(f[4], 210, 290);

        JLabel nama = new JLabel(f[0], JLabel.CENTER);
        nama.setForeground(white);
        nama.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel detail = new JLabel(
                f[1] + " | " + f[2] + " | Rp" + f[3],
                JLabel.CENTER
        );

        detail.setForeground(Color.LIGHT_GRAY);

        JPanel bawah = new JPanel(
                new GridLayout(withButton ? 3 : 2, 1, 8, 8)
        );

        bawah.setOpaque(false);

        bawah.add(nama);
        bawah.add(detail);

        if (withButton) {

            JButton pilih = button("PESAN TIKET");

            pilih.addActionListener(e -> {

                selectedFilm = f[0];
                selectedJam = f[2];

                try {
                    hargaTiket = Integer.parseInt(f[3]);
                } catch (Exception ex) {
                    hargaTiket = 35000;
                }

                selectedSeats.clear();

                mainPanel.add(appPage(seatContent()), "seat");
                cardLayout.show(mainPanel, "seat");
            });

            bawah.add(pilih);
        }

        movie.add(poster, BorderLayout.CENTER);
        movie.add(bawah, BorderLayout.SOUTH);

        return movie;
    }

    JPanel seatContent() {

        JPanel panel = basePanel();

        panel.add(
                topHeader("Pilih Kursi - " + selectedFilm),
                BorderLayout.NORTH
        );

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(bg);

        JLabel screen = new JLabel(
                "=========== LAYAR BIOSKOP ===========",
                JLabel.CENTER
        );

        screen.setForeground(gold);
        screen.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel seats = new JPanel(new GridLayout(5, 8, 10, 10));

        seats.setBackground(bg);

        seats.setBorder(
                BorderFactory.createEmptyBorder(
                        40,
                        180,
                        40,
                        180
                )
        );

        String[] rows = {"A","B","C","D","E"};

        for(String r : rows){

            for(int i=1;i<=8;i++){

                String nomor = r + i;

                JButton s = new JButton(nomor);

                s.setBackground(green);
                s.setForeground(white);
                s.setFocusPainted(false);

                s.setCursor(
                        new Cursor(Cursor.HAND_CURSOR)
                );

                if(nomor.equals("A3")
                        || nomor.equals("B5")
                        || nomor.equals("D2")){

                    s.setBackground(new Color(90,90,100));
                    s.setEnabled(false);
                }

                s.addActionListener(e -> {

                    Toolkit.getDefaultToolkit().beep();

                    JButton btn = (JButton)e.getSource();

                    if(selectedSeats.contains(btn.getText())){

                        selectedSeats.remove(btn.getText());

                        btn.setBackground(green);

                        btn.setBorder(
                                UIManager.getBorder("Button.border")
                        );

                    }else{

                        selectedSeats.add(btn.getText());

                        btn.setBackground(cyan);

                        btn.setBorder(
                                BorderFactory.createLineBorder(
                                        Color.WHITE,
                                        2
                                )
                        );
                    }

                    updateTotal();
                });

                seats.add(s);
            }
        }

        center.add(screen, BorderLayout.NORTH);
        center.add(seats, BorderLayout.CENTER);

        kursiLabel = labelCenter("Kursi Dipilih: -");
        totalLabel = labelCenter("Total: Rp0");

        JLabel legend =
                labelCenter(
                        "Hijau: Tersedia | Biru: Dipilih | Abu-Abu: Terisi"
                );

        JButton checkout = button("CHECKOUT");

        checkout.addActionListener(
                e -> prosesPembayaran()
        );

        JPanel bottom =
                new JPanel(
                        new GridLayout(4,1,10,10)
                );

        bottom.setBackground(bg);

        bottom.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        280,
                        30,
                        280
                )
        );

        bottom.add(legend);
        bottom.add(kursiLabel);
        bottom.add(totalLabel);
        bottom.add(checkout);

        panel.add(center, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    void prosesPembayaran() {

        if (selectedSeats.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih kursi dulu!");
            return;
        }

        int total = selectedSeats.size() * hargaTiket;
        String[] metodeList = {
                "QRIS",
                "DANA",
                "ShopeePay",
                "GoPay",
                "OVO",
                "LinkAja",
                "Transfer Bank BCA",
                "Transfer Bank BRI",
                "Transfer Bank Mandiri",
                "Transfer Bank BNI",
                "Tunai"
        };

        String metodePembayaran = (String) JOptionPane.showInputDialog(
                this,
                "Pilih metode pembayaran:",
                "Metode Pembayaran",
                JOptionPane.QUESTION_MESSAGE,
                null,
                metodeList,
                metodeList[0]
        );

        if (metodePembayaran == null) {
            JOptionPane.showMessageDialog(this, "Pembayaran dibatalkan!");
            return;
        }

        String kodePembayaran = "PAY-" + System.currentTimeMillis();
        String waktuBayar = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Metode pembayaran: " + metodePembayaran +
                        "\nTotal pembayaran: Rp" + total +
                        "\nKode Pembayaran: " + kodePembayaran +
                        "\nWaktu: " + waktuBayar +
                        "\n\nLanjutkan ke halaman pembayaran?\nBatas waktu bayar 10 menit.",
                "Konfirmasi Pembayaran",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {

            mainPanel.add(
                    appPage(paymentWaitingContent(total, kodePembayaran, waktuBayar, metodePembayaran)),
                    "payment"
            );

            cardLayout.show(mainPanel, "payment");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Pembayaran dibatalkan!",
                    "Pembayaran Dibatalkan",
                    JOptionPane.ERROR_MESSAGE
            );

            selesaikanPembayaran(total, "GAGAL", kodePembayaran, waktuBayar, metodePembayaran);
        }
    }

    JPanel paymentWaitingContent(int total, String kodePembayaran, String waktuBayar, String metodePembayaran) {

        JPanel panel = basePanel();

        panel.add(
                topHeader("Menunggu Pembayaran"),
                BorderLayout.NORTH
        );

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(bg);

        JPanel box = new JPanel(new BorderLayout(15, 15));
        box.setPreferredSize(new Dimension(620, 520));
        box.setBackground(card);
        box.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(gold, 3),
                        BorderFactory.createEmptyBorder(25, 25, 25, 25)
                )
        );

        JLabel title = new JLabel("SCAN UNTUK MEMBAYAR", JLabel.CENTER);
        title.setForeground(gold);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        String isiQR =
                "PEMBAYARAN CINEMA\n" +
                        "Kode: " + kodePembayaran + "\n" +
                        "Film: " + selectedFilm + "\n" +
                        "Jam: " + selectedJam + "\n" +
                        "Kursi: " + selectedSeats + "\n" +
                        "Total: Rp" + total + "\n" +
                        "Metode: " + metodePembayaran + "\n" +
                        "Batas Bayar: 10 menit";

        JLabel qr = qrLabel(isiQR);

        JLabel info = labelCenter(
                "<html><center>Total: Rp" + total +
                        "<br>Metode: " + metodePembayaran +
                        "<br>Kode: " + kodePembayaran +
                        "<br>Status akan otomatis dicek setelah QR/payment diproses.</center></html>"
        );

        JLabel timerLabel = labelCenter("Sisa waktu bayar: 10:00");
        JLabel statusLabel = labelCenter("Status: MENUNGGU PEMBAYARAN");

        JButton batal = button("BATALKAN PEMBAYARAN");

        final int[] sisaDetik = {600};
        final boolean[] selesai = {false};

        Timer countdownTimer = new Timer(1000, null);
        Timer autoCheckTimer = new Timer(7000, null);

        countdownTimer.addActionListener(e -> {

            if (selesai[0]) {
                countdownTimer.stop();
                return;
            }

            sisaDetik[0]--;

            int menit = sisaDetik[0] / 60;
            int detik = sisaDetik[0] % 60;

            timerLabel.setText(
                    String.format("Sisa waktu bayar: %02d:%02d", menit, detik)
            );

            if (sisaDetik[0] <= 0) {

                selesai[0] = true;
                countdownTimer.stop();
                autoCheckTimer.stop();

                JOptionPane.showMessageDialog(
                        this,
                        "Waktu pembayaran habis.\nPembayaran otomatis gagal!",
                        "Pembayaran Gagal",
                        JOptionPane.ERROR_MESSAGE
                );

                selesaikanPembayaran(total, "GAGAL", kodePembayaran, waktuBayar, metodePembayaran);
            }
        });

        autoCheckTimer.addActionListener(e -> {

            if (selesai[0]) {
                autoCheckTimer.stop();
                return;
            }

            selesai[0] = true;
            countdownTimer.stop();
            autoCheckTimer.stop();

            boolean berhasil = Math.random() >= 0.25;

            if (berhasil) {

                statusLabel.setText("Status: PEMBAYARAN BERHASIL");

                JOptionPane.showMessageDialog(
                        this,
                        "Pembayaran berhasil otomatis!\n\nBukti Pembayaran: " + kodePembayaran +
                                "\nWaktu Bayar: " + waktuBayar,
                        "Pembayaran Sukses",
                        JOptionPane.INFORMATION_MESSAGE
                );

                selesaikanPembayaran(total, "LUNAS", kodePembayaran, waktuBayar, metodePembayaran);

            } else {

                statusLabel.setText("Status: PEMBAYARAN GAGAL");

                JOptionPane.showMessageDialog(
                        this,
                        "Pembayaran gagal otomatis!\nPenyebab: transaksi tidak terkonfirmasi oleh sistem.",
                        "Pembayaran Gagal",
                        JOptionPane.ERROR_MESSAGE
                );

                selesaikanPembayaran(total, "GAGAL", kodePembayaran, waktuBayar, metodePembayaran);
            }
        });

        batal.addActionListener(e -> {

            if (!selesai[0]) {

                selesai[0] = true;
                countdownTimer.stop();
                autoCheckTimer.stop();

                JOptionPane.showMessageDialog(
                        this,
                        "Pembayaran dibatalkan!",
                        "Pembayaran Dibatalkan",
                        JOptionPane.ERROR_MESSAGE
                );

                selesaikanPembayaran(total, "GAGAL", kodePembayaran, waktuBayar, metodePembayaran);
            }
        });

        JPanel infoPanel = new JPanel(new GridLayout(4, 1, 8, 8));
        infoPanel.setOpaque(false);
        infoPanel.add(info);
        infoPanel.add(timerLabel);
        infoPanel.add(statusLabel);
        infoPanel.add(batal);

        box.add(title, BorderLayout.NORTH);
        box.add(qr, BorderLayout.CENTER);
        box.add(infoPanel, BorderLayout.SOUTH);

        center.add(box);
        panel.add(center, BorderLayout.CENTER);

        countdownTimer.start();
        autoCheckTimer.setRepeats(false);
        autoCheckTimer.start();

        return panel;
    }

    void selesaikanPembayaran(int total, String status, String kodePembayaran, String waktuBayar, String metodePembayaran) {

        transaksiList.add(new String[]{
                selectedFilm,
                selectedJam,
                selectedSeats.toString(),
                String.valueOf(total),
                status,
                kodePembayaran,
                waktuBayar,
                metodePembayaran
        });

        mainPanel.add(
                appPage(ticketContent(total, status, kodePembayaran, waktuBayar, metodePembayaran)),
                "ticket"
        );

        cardLayout.show(mainPanel, "ticket");
    }

    JPanel ticketContent(int total, String status, String kodePembayaran, String waktuBayar, String metodePembayaran){

        JPanel panel = new GradientPanel();
        panel.setLayout(new GridBagLayout());

        JPanel ticket = new JPanel(new BorderLayout(10, 10));

        ticket.setPreferredSize(new Dimension(460, 560));
        ticket.setBackground(Color.WHITE);

        ticket.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(gold, 3),
                        BorderFactory.createEmptyBorder(25, 25, 25, 25)
                )
        );

        JLabel title =
                new JLabel("CINEMA TICKET", JLabel.CENTER);

        title.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        title.setForeground(
                new Color(20, 20, 30)
        );

        JPanel info = new JPanel(new GridLayout(10, 1, 5, 5));
        info.setBackground(Color.WHITE);

        info.add(new JLabel("Film     : " + selectedFilm));
        info.add(new JLabel("Jam      : " + selectedJam));
        info.add(new JLabel("Studio   : 1"));
        info.add(new JLabel("Kursi    : " + selectedSeats));
        info.add(new JLabel("Total    : Rp" + total));
        info.add(new JLabel("Status   : " + status));
        info.add(new JLabel("Metode   : " + metodePembayaran));
        info.add(new JLabel("Bukti    : " + kodePembayaran));
        info.add(new JLabel("Waktu    : " + waktuBayar));
        info.add(new JLabel("Scan QR untuk melihat detail tiket"));

        String isiQR =
                "CINEMA TICKET\n" +
                        "Film: " + selectedFilm + "\n" +
                        "Jam: " + selectedJam + "\n" +
                        "Studio: 1\n" +
                        "Kursi: " + selectedSeats + "\n" +
                        "Total: Rp" + total + "\n" +
                        "Status: " + status + "\n" +
                        "Metode Pembayaran: " + metodePembayaran + "\n" +
                        "Bukti Pembayaran: " + kodePembayaran + "\n" +
                        "Waktu Pembayaran: " + waktuBayar;

        JLabel qr = qrLabel(isiQR);

        JButton selesai = button("SELESAI");

        selesai.addActionListener(e -> {
            selectedSeats.clear();
            refreshPages();
            cardLayout.show(mainPanel, "dashboard");
        });

        ticket.add(title, BorderLayout.NORTH);
        ticket.add(info, BorderLayout.CENTER);
        ticket.add(qr, BorderLayout.EAST);
        ticket.add(selesai, BorderLayout.SOUTH);

        panel.add(ticket);

        return panel;
    }

    JPanel filmContent() {

        JPanel panel = basePanel();

        panel.add(
                topHeader("Kelola Data Film"),
                BorderLayout.NORTH
        );

        final int[] selectedIndex = {-1};

        JTextField judul = new JTextField();
        JTextField genre = new JTextField();
        JTextField jam = new JTextField();
        JTextField harga = new JTextField();
        JTextField poster = new JTextField();

        inputStyle(judul);
        inputStyle(genre);
        inputStyle(jam);
        inputStyle(harga);
        inputStyle(poster);

        JButton pilihGambar = button("PILIH");

        JLabel previewPoster = new JLabel(
                "PREVIEW",
                JLabel.CENTER
        );

        previewPoster.setPreferredSize(
                new Dimension(120, 170)
        );

        previewPoster.setForeground(Color.LIGHT_GRAY);
        previewPoster.setBorder(
                BorderFactory.createLineBorder(gold, 2)
        );

        pilihGambar.addActionListener(e -> {

            JFileChooser chooser =
                    new JFileChooser();

            int result =
                    chooser.showOpenDialog(this);

            if(result ==
                    JFileChooser.APPROVE_OPTION){

                String path =
                        chooser.getSelectedFile()
                                .getAbsolutePath();

                poster.setText(path);

                ImageIcon icon =
                        new ImageIcon(path);

                Image img =
                        icon.getImage()
                                .getScaledInstance(
                                        120,
                                        170,
                                        Image.SCALE_SMOOTH
                                );

                previewPoster.setIcon(
                        new ImageIcon(img)
                );

                previewPoster.setText("");
            }
        });

        JPanel listFilm = new JPanel();
        listFilm.setLayout(new BoxLayout(listFilm, BoxLayout.Y_AXIS));
        listFilm.setBackground(bg);
        listFilm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (int i = 0; i < filmList.size(); i++) {

            int index = i;
            String[] f = filmList.get(i);

            JPanel item = new JPanel(new BorderLayout(15, 10));
            item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
            item.setPreferredSize(new Dimension(500, 110));
            item.setBackground(card);
            item.setCursor(new Cursor(Cursor.HAND_CURSOR));

            item.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(65, 85, 130), 2),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
            ));

            JLabel posterMini = posterLabel(f[4], 65, 90);

            JLabel info = new JLabel(
                    "<html>" +
                            "<div style='color:white; font-size:14px; font-weight:bold;'>" + f[0] + "</div>" +
                            "<div style='color:#cccccc; font-size:11px;'>" + f[1] + "</div>" +
                            "<div style='color:#ffd15a; font-size:11px;'>Jam " + f[2] + " | Rp" + f[3] + "</div>" +
                            "<div style='color:#8fa0c0; font-size:10px;'>" + f[4] + "</div>" +
                            "</html>"
            );

            JLabel nomor = new JLabel(String.valueOf(index + 1), JLabel.CENTER);
            nomor.setForeground(gold);
            nomor.setFont(new Font("Arial", Font.BOLD, 20));
            nomor.setPreferredSize(new Dimension(35, 90));

            JPanel left = new JPanel(new BorderLayout(10, 10));
            left.setOpaque(false);
            left.add(nomor, BorderLayout.WEST);
            left.add(posterMini, BorderLayout.CENTER);

            JButton pilihItem = button("PILIH");
            pilihItem.setPreferredSize(new Dimension(90, 35));

            pilihItem.addActionListener(e -> {

                selectedIndex[0] = index;

                judul.setText(f[0]);
                genre.setText(f[1]);
                jam.setText(f[2]);
                harga.setText(f[3]);
                poster.setText(f[4]);

                ImageIcon icon = new ImageIcon(f[4]);

                if(icon.getIconWidth() > 0){

                    Image img =
                            icon.getImage()
                                    .getScaledInstance(
                                            120,
                                            170,
                                            Image.SCALE_SMOOTH
                                    );

                    previewPoster.setIcon(new ImageIcon(img));
                    previewPoster.setText("");

                } else {

                    previewPoster.setIcon(null);
                    previewPoster.setText("PREVIEW");
                }
            });

            item.add(left, BorderLayout.WEST);
            item.add(info, BorderLayout.CENTER);
            item.add(pilihItem, BorderLayout.EAST);

            listFilm.add(item);
            listFilm.add(Box.createVerticalStrut(12));
        }

        JScrollPane scroll = new JScrollPane(listFilm);
        scroll.getViewport().setBackground(bg);
        scroll.setBackground(bg);
        scroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(65, 85, 130), 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JPanel form =
                new JPanel(
                        new GridLayout(9, 2, 10, 10)
                );

        form.setBackground(new Color(12, 15, 25));
        form.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(65, 85, 130), 2),
                        BorderFactory.createEmptyBorder(25, 25, 25, 25)
                )
        );

        form.add(label("Judul Film"));
        form.add(judul);

        form.add(label("Genre"));
        form.add(genre);

        form.add(label("Jam Tayang"));
        form.add(jam);

        form.add(label("Harga Tiket"));
        form.add(harga);

        form.add(label("Path Poster"));
        form.add(poster);

        form.add(new JLabel(""));
        form.add(pilihGambar);

        form.add(new JLabel(""));
        form.add(previewPoster);

        JButton tambah = button("TAMBAH");

        tambah.addActionListener(e -> {

            if (judul.getText().isEmpty()
                    || genre.getText().isEmpty()
                    || jam.getText().isEmpty()
                    || harga.getText().isEmpty()
                    || poster.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Data belum lengkap!"
                );

                return;
            }

            String[] data = {
                    judul.getText(),
                    genre.getText(),
                    jam.getText(),
                    harga.getText(),
                    poster.getText()
            };

            filmList.add(data);

judul.setText("");
genre.setText("");
jam.setText("");
harga.setText("");
poster.setText("");
previewPoster.setIcon(null);
previewPoster.setText("PREVIEW");

mainPanel.removeAll();
mainPanel.add(loginPage(), "login");
mainPanel.add(registerPage(), "register");
refreshPages();
mainPanel.revalidate();
mainPanel.repaint();

cardLayout.show(mainPanel, "film");
        });

        JButton hapus = button("HAPUS");

        hapus.addActionListener(e -> {

            if (selectedIndex[0] >= 0 && selectedIndex[0] < filmList.size()) {

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Yakin ingin menghapus film ini?",
                        "Konfirmasi Hapus",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    filmList.remove(selectedIndex[0]);
                    selectedIndex[0] = -1;

                    refreshPages();
                    cardLayout.show(mainPanel, "film");
                }

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Pilih film dulu dari daftar item!"
                );
            }
        });

        JPanel btn =
                new JPanel(
                        new GridLayout(1, 2, 20, 20)
                );

        btn.setBackground(new Color(12, 15, 25));

        btn.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        btn.add(tambah);
        btn.add(hapus);

        JPanel rightPanel =
                new JPanel(
                        new BorderLayout()
                );

        rightPanel.setPreferredSize(
                new Dimension(350, 0)
        );

        rightPanel.setBackground(card);

        rightPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(65,85,130),
                                2
                        ),
                        BorderFactory.createEmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );

        rightPanel.add(form, BorderLayout.CENTER);
        rightPanel.add(btn, BorderLayout.SOUTH);

        JPanel content =
                new JPanel(
                        new BorderLayout(20,20)
                );

        content.setBackground(bg);

        content.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        content.add(scroll, BorderLayout.CENTER);
        content.add(
                rightPanel,
                BorderLayout.EAST
        );

        panel.add(
                content,
                BorderLayout.CENTER
        );

        return panel;
    }

    JPanel laporanContent() {

        JPanel panel = basePanel();

        panel.add(
                topHeader("Laporan Transaksi"),
                BorderLayout.NORTH
        );

        String[] col = {
                "Film",
                "Jam",
                "Kursi",
                "Total",
                "Status",
                "Bukti Pembayaran",
                "Waktu Pembayaran",
                "Metode"
        };

        DefaultTableModel model =
                new DefaultTableModel(col, 0);

        for (String[] t : transaksiList) {
            model.addRow(t);
        }

        JTable table = new JTable(model);
        table.setRowHeight(36);
        table.setBackground(card);
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(55, 70, 100));
        table.setSelectionBackground(cyan);
        table.setSelectionForeground(Color.BLACK);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        table.setFillsViewportHeight(true);

        table.getTableHeader().setBackground(new Color(18, 22, 35));
        table.getTableHeader().setForeground(gold);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JLabel total =
                labelCenter(
                        "Total Pendapatan: Rp" +
                                totalPendapatan()
                );

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(card);
        scroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(65, 85, 130), 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        panel.add(scroll, BorderLayout.CENTER);
        panel.add(total, BorderLayout.SOUTH);

        return panel;
    }

    JPanel topHeader(String text) {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(dark);

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        25,
                        20,
                        25
                )
        );

        JLabel title = new JLabel(text);

        title.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        title.setForeground(white);

        clockLabel = new JLabel();
        clockLabel.setForeground(gold);

        clockLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        Timer timer =
                new Timer(
                        1000,
                        e -> clockLabel.setText(
                                new SimpleDateFormat("HH:mm:ss")
                                        .format(new Date())
                        )
                );

        timer.start();

        header.add(title, BorderLayout.WEST);
        header.add(clockLabel, BorderLayout.EAST);

        return header;
    }

    JPanel statCard(String title, String value) {

        JPanel p = new JPanel(new GridLayout(2, 1));

        p.setBackground(card);

        p.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(gold, 2),
                        BorderFactory.createEmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );
        
        JLabel t =
                new JLabel(title, JLabel.CENTER);

        t.setForeground(Color.LIGHT_GRAY);

        t.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        JLabel v =
                new JLabel(value, JLabel.CENTER);

        v.setForeground(gold);

        v.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        p.add(t);
        p.add(v);

        return p;
    }

    JLabel posterLabel(String path, int w, int h) {

        ImageIcon icon = new ImageIcon(path);

        if (icon.getIconWidth() <= 0) {

            JLabel kosong =
                    new JLabel(
                            "POSTER TIDAK ADA",
                            JLabel.CENTER
                    );

            kosong.setForeground(Color.LIGHT_GRAY);

            kosong.setPreferredSize(
                    new Dimension(w, h)
            );

            return kosong;
        }

        Image img = icon.getImage();

        Image scaled =
                img.getScaledInstance(
                        w,
                        h,
                        Image.SCALE_SMOOTH
                );

        JLabel label =
                new JLabel(
                        new ImageIcon(scaled),
                        JLabel.CENTER
                );

        label.setPreferredSize(
                new Dimension(w, h)
        );

        return label;
    }

    JLabel qrLabel(String text) {

        try {

            BitMatrix matrix =
                    new MultiFormatWriter().encode(
                            text,
                            BarcodeFormat.QR_CODE,
                            180,
                            180
                    );

            java.awt.image.BufferedImage image =
                    MatrixToImageWriter.toBufferedImage(matrix);

            return new JLabel(
                    new ImageIcon(image),
                    JLabel.CENTER
            );

        } catch (Exception e) {

            return new JLabel(
                    "QR GAGAL DIBUAT",
                    JLabel.CENTER
            );
        }
    }

    JButton button(String text) {

        JButton b = new JButton(text);

        b.setBackground(blue);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);

        b.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        b.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        b.setBorder(
                BorderFactory.createLineBorder(cyan, 2)
        );

        b.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {

                b.setBackground(cyan);

                b.setForeground(
                        new Color(10, 10, 20)
                );

                b.setBorder(
                        BorderFactory.createLineBorder(
                                gold,
                                2
                        )
                );
            }

            public void mouseExited(MouseEvent e) {

                b.setBackground(blue);
                b.setForeground(Color.WHITE);

                b.setBorder(
                        BorderFactory.createLineBorder(
                                cyan,
                                2
                        )
                );
            }
        });

        return b;
    }

    void transparentScroll(JScrollPane scrollPane) {
    scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
        @Override
        protected void configureScrollBarColors() {
            this.thumbColor = new Color(0, 220, 255, 120);
            this.trackColor = new Color(0, 0, 0, 0);
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            JButton btn = new JButton("▲");
            btn.setForeground(cyan);
            btn.setBackground(new Color(0, 0, 0, 0));
            btn.setBorder(null);
            return btn;
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            JButton btn = new JButton("▼");
            btn.setForeground(cyan);
            btn.setBackground(new Color(0, 0, 0, 0));
            btn.setBorder(null);
            return btn;
        }
    });

    scrollPane.getVerticalScrollBar().setOpaque(false);
    scrollPane.setOpaque(false);
    scrollPane.getViewport().setOpaque(false);
}

    void inputStyle(JTextField t) {
        t.setBackground(new Color(18, 22, 35));
        t.setForeground(Color.WHITE);
        t.setCaretColor(Color.WHITE);
        t.setFont(new Font("Arial", Font.PLAIN, 14));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(65, 85, 130), 2),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    void cardHoverEffect(JPanel panel) {

        panel.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {

                panel.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        cyan,
                                        3
                                ),
                                BorderFactory.createEmptyBorder(
                                        18,
                                        18,
                                        18,
                                        18
                                )
                        )
                );
            }

            public void mouseExited(MouseEvent e) {

                panel.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        new Color(65, 85, 130),
                                        2
                                ),
                                BorderFactory.createEmptyBorder(
                                        18,
                                        18,
                                        18,
                                        18
                                )
                        )
                );
            }
        });
    }

    void updateTotal() {

        kursiLabel.setText(
                "Kursi Dipilih: " + selectedSeats
        );

        totalLabel.setText(
                "Total: Rp" +
                        selectedSeats.size() * hargaTiket
        );
    }

    int totalPendapatan() {

        int total = 0;

        for (String[] t : transaksiList) {

            if (t.length >= 5 && t[4].equals("LUNAS")) {

                total += Integer.parseInt(t[3]);
            }
        }

        return total;
    }

    void refreshPages() {

        mainPanel.add(
                appPage(dashboardContent()),
                "dashboard"
        );

        mainPanel.add(
                appPage(filmContent()),
                "film"
        );

        mainPanel.add(
                appPage(bookingContent()),
                "booking"
        );

        mainPanel.add(
                appPage(laporanContent()),
                "laporan"
        );
    }

    JPanel basePanel() {

        JPanel p = new JPanel(new BorderLayout());

        p.setBackground(bg);

        return p;
    }

    JLabel label(String text) {

        JLabel l = new JLabel(text);

        l.setForeground(white);

        l.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        return l;
    }

    JLabel labelCenter(String text) {

        JLabel l =
                new JLabel(text, JLabel.CENTER);

        l.setForeground(white);

        l.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        return l;
    }

    static class GradientPanel extends JPanel {

        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 =
                    (Graphics2D) g;

            GradientPaint gp =
                    new GradientPaint(
                            0,
                            0,
                            new Color(8, 10, 20),
                            getWidth(),
                            getHeight(),
                            new Color(0, 75, 160)
                    );

            g2.setPaint(gp);

            g2.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new CinemaBookingModern()
                    .setVisible(true);
        });
    }
}