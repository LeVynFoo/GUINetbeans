/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package rentalconsole;import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Dashboard extends javax.swing.JFrame {

    private int idUser;   // ID penyewa dari Login

    // === CONSTRUCTOR UTAMA ===
    public Dashboard(int idUser) {
        this.idUser = idUser;
        initComponents();
        loadKetersediaan();
        loadRiwayat();
    }

    // === CONSTRUCTOR UNTUK NETBEANS PREVIEW SAJA ===
    public Dashboard() {
        this(0); // default idUser = 0 untuk preview
    }


    private void loadKetersediaan() {
        try {
            Connection conn = ConnectorDB.configDB();
            String sql = "SELECT kategori, zona, stok FROM konsol";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String kategori = rs.getString("kategori");
                int zona = rs.getInt("zona");
                int stok = rs.getInt("stok");

                switch (kategori) {
                    case "REGULER":
                        if (zona == 1) znangka1.setText("" + stok);
                        if (zona == 2) znangka2.setText("" + stok);
                        break;

                    case "VIP":
                        if (zona == 1) znangka3.setText("" + stok);
                        if (zona == 2) znangka4.setText("" + stok);
                        break;

                    case "VVIP":
                        if (zona == 1) znangka5.setText("" + stok);
                        if (zona == 2) znangka6.setText("" + stok);
                        break;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal load stok: " + e.getMessage());
        }
    }

    private void loadRiwayat() {
        try {
            Connection conn = ConnectorDB.configDB();

            String sql = """
                SELECT p.username, k.jenis_konsol, s.durasi_jam, k.tarif_perjam
                FROM sewa s
                JOIN penyewa p ON s.id_penyewa = p.id_penyewa
                JOIN konsol k ON s.id_konsol = k.id_konsol
                WHERE s.id_penyewa = ?
            """;

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, idUser);
            ResultSet rs = pst.executeQuery();

            javax.swing.table.DefaultTableModel model =
                    new javax.swing.table.DefaultTableModel(
                        new Object[]{"Username", "Jenis Konsol", "Durasi", "Jumlah"}, 0);

            while (rs.next()) {
                int durasi = rs.getInt("durasi_jam");
                int tarif = rs.getInt("tarif_perjam");
                int total = durasi * tarif;

                model.addRow(new Object[]{
                        rs.getString("username"),
                        rs.getString("jenis_konsol"),
                        durasi + " Jam",
                        "Rp " + total
                });
            }

            TblInfo.setModel(model);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal load riwayat: " + e.getMessage());
        }
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roundedButton1 = new rentalconsole.Bentuk.RoundedButton();
        pn_kiri = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        rSMaterialButtonRectangle1 = new rojerusan.RSMaterialButtonRectangle();
        ContentPanel = new javax.swing.JPanel();
        PS5Panel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        rSComboMetro1 = new rojerusan.RSComboMetro();
        pn_kanan = new javax.swing.JPanel();
        gradient1 = new rentalconsole.Bentuk.Gradient();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TblInfo = new javax.swing.JTable();
        RegulerPnl = new rentalconsole.Bentuk.RoundedPanel();
        jLabel16 = new javax.swing.JLabel();
        shadowPanel1 = new rentalconsole.Bentuk.ShadowPanel();
        jLabel4 = new javax.swing.JLabel();
        znangka1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        shadowPanel5 = new rentalconsole.Bentuk.ShadowPanel();
        jLabel7 = new javax.swing.JLabel();
        znangka2 = new javax.swing.JLabel();
        VIPpnl = new rentalconsole.Bentuk.RoundedPanel();
        jLabel18 = new javax.swing.JLabel();
        shadowPanel6 = new rentalconsole.Bentuk.ShadowPanel();
        jLabel9 = new javax.swing.JLabel();
        znangka3 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        shadowPanel7 = new rentalconsole.Bentuk.ShadowPanel();
        jLabel13 = new javax.swing.JLabel();
        znangka4 = new javax.swing.JLabel();
        VVIPpnl = new rentalconsole.Bentuk.RoundedPanel();
        jLabel19 = new javax.swing.JLabel();
        shadowPanel8 = new rentalconsole.Bentuk.ShadowPanel();
        jLabel15 = new javax.swing.JLabel();
        znangka5 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        shadowPanel9 = new rentalconsole.Bentuk.ShadowPanel();
        jLabel23 = new javax.swing.JLabel();
        znangka6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pn_kiri.setBackground(new java.awt.Color(204, 204, 204));
        pn_kiri.setPreferredSize(new java.awt.Dimension(250, 720));

        jLabel3.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel3.setText("Seva Station");

        rSMaterialButtonRectangle1.setBackground(new java.awt.Color(2, 78, 142));
        rSMaterialButtonRectangle1.setText("Sewa");
        rSMaterialButtonRectangle1.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        rSMaterialButtonRectangle1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rSMaterialButtonRectangle1ActionPerformed(evt);
            }
        });

        PS5Panel.setLayout(new java.awt.CardLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/rentalconsole/BG/image 2.png"))); // NOI18N
        jLabel2.setText("jLabel2");
        PS5Panel.add(jLabel2, "card2");

        jLabel6.setText("Bermain game AAA terbaru tanpa");
        PS5Panel.add(jLabel6, "card3");

        javax.swing.GroupLayout ContentPanelLayout = new javax.swing.GroupLayout(ContentPanel);
        ContentPanel.setLayout(ContentPanelLayout);
        ContentPanelLayout.setHorizontalGroup(
            ContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PS5Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        ContentPanelLayout.setVerticalGroup(
            ContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PS5Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(426, Short.MAX_VALUE))
        );

        rSComboMetro1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Pilih konsol", "PS%", "XBOX", "Nitendo" }));
        rSComboMetro1.setActionCommand("Pilih konsol");
        rSComboMetro1.setColorArrow(new java.awt.Color(51, 102, 255));
        rSComboMetro1.setColorBorde(new java.awt.Color(51, 0, 255));
        rSComboMetro1.setColorFondo(new java.awt.Color(51, 102, 255));
        rSComboMetro1.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        rSComboMetro1.setName("Pilih Konsol\nPS5\nXBOX\nNitendo"); // NOI18N

        javax.swing.GroupLayout pn_kiriLayout = new javax.swing.GroupLayout(pn_kiri);
        pn_kiri.setLayout(pn_kiriLayout);
        pn_kiriLayout.setHorizontalGroup(
            pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_kiriLayout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_kiriLayout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(56, 56, 56))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_kiriLayout.createSequentialGroup()
                        .addComponent(rSMaterialButtonRectangle1, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_kiriLayout.createSequentialGroup()
                .addGroup(pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(ContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pn_kiriLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(rSComboMetro1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)))
                .addContainerGap())
        );
        pn_kiriLayout.setVerticalGroup(
            pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kiriLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(rSMaterialButtonRectangle1, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rSComboMetro1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(pn_kiri, java.awt.BorderLayout.LINE_START);

        pn_kanan.setLayout(new java.awt.BorderLayout());

        gradient1.setColorEnd(new java.awt.Color(0, 204, 255));
        gradient1.setColorStart(new java.awt.Color(51, 51, 255));
        gradient1.setPreferredSize(new java.awt.Dimension(1180, 70));

        javax.swing.GroupLayout gradient1Layout = new javax.swing.GroupLayout(gradient1);
        gradient1.setLayout(gradient1Layout);
        gradient1Layout.setHorizontalGroup(
            gradient1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1309, Short.MAX_VALUE)
        );
        gradient1Layout.setVerticalGroup(
            gradient1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        pn_kanan.add(gradient1, java.awt.BorderLayout.PAGE_START);

        TblInfo.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        TblInfo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Username", "Jenis Konsol", "Durasi", "Jumlah"
            }
        ));
        jScrollPane1.setViewportView(TblInfo);

        jLabel16.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel16.setText("Reguler");

        jLabel4.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel4.setText("Tersedia");

        znangka1.setFont(new java.awt.Font("Poppins", 1, 36)); // NOI18N
        znangka1.setText("10");

        javax.swing.GroupLayout shadowPanel1Layout = new javax.swing.GroupLayout(shadowPanel1);
        shadowPanel1.setLayout(shadowPanel1Layout);
        shadowPanel1Layout.setHorizontalGroup(
            shadowPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel1Layout.createSequentialGroup()
                .addGroup(shadowPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(shadowPanel1Layout.createSequentialGroup()
                        .addGap(126, 126, 126)
                        .addComponent(znangka1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(shadowPanel1Layout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        shadowPanel1Layout.setVerticalGroup(
            shadowPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(znangka1)
                .addContainerGap())
        );

        jLabel1.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel1.setText("Zona 2");

        jLabel5.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel5.setText("Zona 1");

        jLabel7.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel7.setText("Tersedia");

        znangka2.setFont(new java.awt.Font("Poppins", 1, 36)); // NOI18N
        znangka2.setText("10");

        javax.swing.GroupLayout shadowPanel5Layout = new javax.swing.GroupLayout(shadowPanel5);
        shadowPanel5.setLayout(shadowPanel5Layout);
        shadowPanel5Layout.setHorizontalGroup(
            shadowPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel5Layout.createSequentialGroup()
                .addGroup(shadowPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(shadowPanel5Layout.createSequentialGroup()
                        .addGap(126, 126, 126)
                        .addComponent(znangka2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(shadowPanel5Layout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(100, Short.MAX_VALUE))
        );
        shadowPanel5Layout.setVerticalGroup(
            shadowPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(znangka2)
                .addContainerGap())
        );

        javax.swing.GroupLayout RegulerPnlLayout = new javax.swing.GroupLayout(RegulerPnl);
        RegulerPnl.setLayout(RegulerPnlLayout);
        RegulerPnlLayout.setHorizontalGroup(
            RegulerPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(shadowPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(RegulerPnlLayout.createSequentialGroup()
                .addGroup(RegulerPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(RegulerPnlLayout.createSequentialGroup()
                        .addGroup(RegulerPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(RegulerPnlLayout.createSequentialGroup()
                                .addGap(105, 105, 105)
                                .addComponent(jLabel16))
                            .addGroup(RegulerPnlLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel1)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(shadowPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(RegulerPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(RegulerPnlLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(236, Short.MAX_VALUE)))
        );
        RegulerPnlLayout.setVerticalGroup(
            RegulerPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RegulerPnlLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel16)
                .addGap(32, 32, 32)
                .addComponent(shadowPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(shadowPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
            .addGroup(RegulerPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(RegulerPnlLayout.createSequentialGroup()
                    .addGap(51, 51, 51)
                    .addComponent(jLabel5)
                    .addContainerGap(264, Short.MAX_VALUE)))
        );

        jLabel18.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel18.setText("VIP");

        jLabel9.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel9.setText("Tersedia");

        znangka3.setFont(new java.awt.Font("Poppins", 1, 36)); // NOI18N
        znangka3.setText("5");

        javax.swing.GroupLayout shadowPanel6Layout = new javax.swing.GroupLayout(shadowPanel6);
        shadowPanel6.setLayout(shadowPanel6Layout);
        shadowPanel6Layout.setHorizontalGroup(
            shadowPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel6Layout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, shadowPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(znangka3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(126, 126, 126))
        );
        shadowPanel6Layout.setVerticalGroup(
            shadowPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(znangka3)
                .addContainerGap())
        );

        jLabel11.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel11.setText("Zona 2");

        jLabel12.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel12.setText("Zona 1");

        jLabel13.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel13.setText("Tersedia");

        znangka4.setFont(new java.awt.Font("Poppins", 1, 36)); // NOI18N
        znangka4.setText("5");

        javax.swing.GroupLayout shadowPanel7Layout = new javax.swing.GroupLayout(shadowPanel7);
        shadowPanel7.setLayout(shadowPanel7Layout);
        shadowPanel7Layout.setHorizontalGroup(
            shadowPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel7Layout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, shadowPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(znangka4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(124, 124, 124))
        );
        shadowPanel7Layout.setVerticalGroup(
            shadowPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(znangka4)
                .addContainerGap())
        );

        javax.swing.GroupLayout VIPpnlLayout = new javax.swing.GroupLayout(VIPpnl);
        VIPpnl.setLayout(VIPpnlLayout);
        VIPpnlLayout.setHorizontalGroup(
            VIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(shadowPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VIPpnlLayout.createSequentialGroup()
                .addGroup(VIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VIPpnlLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel11)
                        .addGap(0, 247, Short.MAX_VALUE))
                    .addComponent(shadowPanel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(VIPpnlLayout.createSequentialGroup()
                .addGap(129, 129, 129)
                .addComponent(jLabel18)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(VIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VIPpnlLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(236, Short.MAX_VALUE)))
        );
        VIPpnlLayout.setVerticalGroup(
            VIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VIPpnlLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18)
                .addGap(32, 32, 32)
                .addComponent(shadowPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(shadowPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
            .addGroup(VIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VIPpnlLayout.createSequentialGroup()
                    .addGap(51, 51, 51)
                    .addComponent(jLabel12)
                    .addContainerGap(264, Short.MAX_VALUE)))
        );

        jLabel19.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel19.setText("VVIP");

        jLabel15.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel15.setText("Tersedia");

        znangka5.setFont(new java.awt.Font("Poppins", 1, 36)); // NOI18N
        znangka5.setText("3");

        javax.swing.GroupLayout shadowPanel8Layout = new javax.swing.GroupLayout(shadowPanel8);
        shadowPanel8.setLayout(shadowPanel8Layout);
        shadowPanel8Layout.setHorizontalGroup(
            shadowPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel8Layout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(106, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, shadowPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(znangka5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(127, 127, 127))
        );
        shadowPanel8Layout.setVerticalGroup(
            shadowPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(znangka5)
                .addContainerGap())
        );

        jLabel21.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel21.setText("Zona 2");

        jLabel22.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel22.setText("Zona 1");

        jLabel23.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel23.setText("Tersedia");

        znangka6.setFont(new java.awt.Font("Poppins", 1, 36)); // NOI18N
        znangka6.setText("2");

        javax.swing.GroupLayout shadowPanel9Layout = new javax.swing.GroupLayout(shadowPanel9);
        shadowPanel9.setLayout(shadowPanel9Layout);
        shadowPanel9Layout.setHorizontalGroup(
            shadowPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel9Layout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(100, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, shadowPanel9Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(znangka6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(123, 123, 123))
        );
        shadowPanel9Layout.setVerticalGroup(
            shadowPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shadowPanel9Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel23)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(znangka6)
                .addContainerGap())
        );

        javax.swing.GroupLayout VVIPpnlLayout = new javax.swing.GroupLayout(VVIPpnl);
        VVIPpnl.setLayout(VVIPpnlLayout);
        VVIPpnlLayout.setHorizontalGroup(
            VVIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(shadowPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VVIPpnlLayout.createSequentialGroup()
                .addGroup(VVIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VVIPpnlLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel21)
                        .addGap(0, 247, Short.MAX_VALUE))
                    .addComponent(shadowPanel9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VVIPpnlLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel19)
                .addGap(123, 123, 123))
            .addGroup(VVIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VVIPpnlLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(236, Short.MAX_VALUE)))
        );
        VVIPpnlLayout.setVerticalGroup(
            VVIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VVIPpnlLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19)
                .addGap(32, 32, 32)
                .addComponent(shadowPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(shadowPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
            .addGroup(VVIPpnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VVIPpnlLayout.createSequentialGroup()
                    .addGap(51, 51, 51)
                    .addComponent(jLabel22)
                    .addContainerGap(264, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(RegulerPnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(140, 140, 140)
                .addComponent(VIPpnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(161, 161, 161)
                .addComponent(VVIPpnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(68, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(RegulerPnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(VIPpnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(VVIPpnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 404, Short.MAX_VALUE))
        );

        pn_kanan.add(jPanel1, java.awt.BorderLayout.CENTER);

        getContentPane().add(pn_kanan, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rSMaterialButtonRectangle1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonRectangle1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rSMaterialButtonRectangle1ActionPerformed
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel ContentPanel;
    private javax.swing.JPanel PS5Panel;
    private rentalconsole.Bentuk.RoundedPanel RegulerPnl;
    private javax.swing.JTable TblInfo;
    private rentalconsole.Bentuk.RoundedPanel VIPpnl;
    private rentalconsole.Bentuk.RoundedPanel VVIPpnl;
    private rentalconsole.Bentuk.Gradient gradient1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pn_kanan;
    private javax.swing.JPanel pn_kiri;
    private rojerusan.RSComboMetro rSComboMetro1;
    private rojerusan.RSMaterialButtonRectangle rSMaterialButtonRectangle1;
    private rentalconsole.Bentuk.RoundedButton roundedButton1;
    private rentalconsole.Bentuk.ShadowPanel shadowPanel1;
    private rentalconsole.Bentuk.ShadowPanel shadowPanel5;
    private rentalconsole.Bentuk.ShadowPanel shadowPanel6;
    private rentalconsole.Bentuk.ShadowPanel shadowPanel7;
    private rentalconsole.Bentuk.ShadowPanel shadowPanel8;
    private rentalconsole.Bentuk.ShadowPanel shadowPanel9;
    private javax.swing.JLabel znangka1;
    private javax.swing.JLabel znangka2;
    private javax.swing.JLabel znangka3;
    private javax.swing.JLabel znangka4;
    private javax.swing.JLabel znangka5;
    private javax.swing.JLabel znangka6;
    // End of variables declaration//GEN-END:variables
}
