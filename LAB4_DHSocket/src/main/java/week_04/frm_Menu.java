package week_04;

public class frm_Menu extends javax.swing.JFrame {

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 4 - Diffie-Hellman và Socket");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        jLabel1.setBounds(20, 10, 640, 38);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Chọn form cần mở (có thể mở nhiều form cùng lúc):");
        jLabel2.setBounds(20, 50, 640, 22);
        getContentPane().add(jLabel2);

        btn_alice = new javax.swing.JButton("4.1 Alice");
        btn_alice.setBounds(20, 80, 200, 30);
        btn_alice.addActionListener(evt -> btn_aliceActionPerformed(evt));
        getContentPane().add(btn_alice);

        btn_bob = new javax.swing.JButton("4.1 Bob");
        btn_bob.setBounds(235, 80, 200, 30);
        btn_bob.addActionListener(evt -> btn_bobActionPerformed(evt));
        getContentPane().add(btn_bob);

        btn_descs = new javax.swing.JButton("4.1 DESCS");
        btn_descs.setBounds(450, 80, 200, 30);
        btn_descs.addActionListener(evt -> btn_descsActionPerformed(evt));
        getContentPane().add(btn_descs);

        btn_server = new javax.swing.JButton("4.2 Socket Server");
        btn_server.setBounds(20, 125, 200, 30);
        btn_server.addActionListener(evt -> btn_serverActionPerformed(evt));
        getContentPane().add(btn_server);

        btn_client = new javax.swing.JButton("4.2 Socket Client");
        btn_client.setBounds(235, 125, 200, 30);
        btn_client.addActionListener(evt -> btn_clientActionPerformed(evt));
        getContentPane().add(btn_client);

        btn_sql = new javax.swing.JButton("Kết nối PostgreSQL");
        btn_sql.setBounds(20, 170, 200, 30);
        btn_sql.addActionListener(evt -> btn_sqlActionPerformed(evt));
        getContentPane().add(btn_sql);

        btn_history = new javax.swing.JButton("Xem lịch sử");
        btn_history.setBounds(235, 170, 200, 30);
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));
        getContentPane().add(btn_history);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 220));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_aliceActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_Alice().setVisible(true);
    }

    private void btn_bobActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_Bob().setVisible(true);
    }

    private void btn_descsActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_DESCS().setVisible(true);
    }

    private void btn_serverActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_socket_Server().setVisible(true);
    }

    private void btn_clientActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_socket_Client().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    // Bấm "Run" ở đây = Run Project (F6)
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JButton btn_alice;
    private javax.swing.JButton btn_bob;
    private javax.swing.JButton btn_descs;
    private javax.swing.JButton btn_server;
    private javax.swing.JButton btn_client;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_history;
}