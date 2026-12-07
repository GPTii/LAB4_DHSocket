package week_04;

import java.security.KeyPair;
import java.security.PublicKey;
import javax.swing.JOptionPane;

public class frm_Bob extends javax.swing.JFrame {

    private KeyPair myKeys; // cặp khóa DH của Bob (khóa riêng chỉ nằm trong bộ nhớ)
    private PublicKey peerKey; // khóa công khai của Alice
    private byte[] secret; // bí mật chung

    public frm_Bob() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Bob - Diffie-Hellman");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 600, 34);
        getContentPane().add(jLabel1);

        btn_generate = new javax.swing.JButton("Bob's Key Generate");
        btn_generate.setBounds(20, 52, 200, 30);
        btn_generate.addActionListener(evt -> btn_generateActionPerformed(evt));
        getContentPane().add(btn_generate);

        jLabel2 = new javax.swing.JLabel("→ lưu data_lab4\\B.pub");
        jLabel2.setBounds(230, 56, 250, 22);
        getContentPane().add(jLabel2);

        jLabel3 = new javax.swing.JLabel("Bob public key:");
        jLabel3.setBounds(20, 90, 120, 22);
        getContentPane().add(jLabel3);

        txt_mykey = new javax.swing.JTextArea();
        txt_mykey.setLineWrap(true);
        txt_mykey.setRows(2);
        txt_mykey.setEditable(false);
        jScrollPane1 = new javax.swing.JScrollPane(txt_mykey);
        jScrollPane1.setBounds(20, 113, 600, 50);
        getContentPane().add(jScrollPane1);

        btn_display = new javax.swing.JButton("Alice's Key Display");
        btn_display.setBounds(20, 172, 200, 30);
        btn_display.addActionListener(evt -> btn_displayActionPerformed(evt));
        getContentPane().add(btn_display);

        jLabel4 = new javax.swing.JLabel("← đọc data_lab4\\A.pub");
        jLabel4.setBounds(230, 176, 250, 22);
        getContentPane().add(jLabel4);

        jLabel5 = new javax.swing.JLabel("Alice public key:");
        jLabel5.setBounds(20, 210, 120, 22);
        getContentPane().add(jLabel5);

        txt_peerkey = new javax.swing.JTextArea();
        txt_peerkey.setLineWrap(true);
        txt_peerkey.setRows(2);
        txt_peerkey.setEditable(false);
        jScrollPane2 = new javax.swing.JScrollPane(txt_peerkey);
        jScrollPane2.setBounds(20, 233, 600, 50);
        getContentPane().add(jScrollPane2);

        btn_secret = new javax.swing.JButton("Make Secret Key");
        btn_secret.setBounds(20, 292, 200, 30);
        btn_secret.addActionListener(evt -> btn_secretActionPerformed(evt));
        getContentPane().add(btn_secret);

        jLabel6 = new javax.swing.JLabel("Shared secret:");
        jLabel6.setBounds(20, 330, 120, 22);
        getContentPane().add(jLabel6);

        txt_secret = new javax.swing.JTextArea();
        txt_secret.setLineWrap(true);
        txt_secret.setRows(2);
        txt_secret.setEditable(false);
        jScrollPane3 = new javax.swing.JScrollPane(txt_secret);
        jScrollPane3.setBounds(20, 353, 600, 50);
        getContentPane().add(jScrollPane3);

        jLabel7 = new javax.swing.JLabel("Vân tay SHA-256:");
        jLabel7.setBounds(20, 413, 120, 22);
        getContentPane().add(jLabel7);

        txt_fingerprint = new javax.swing.JTextField("");
        txt_fingerprint.setEditable(false);
        txt_fingerprint.setBounds(140, 410, 200, 28);
        getContentPane().add(txt_fingerprint);

        jLabel8 = new javax.swing.JLabel("(so sánh với form bên kia: phải giống nhau)");
        jLabel8.setBounds(350, 413, 290, 22);
        getContentPane().add(jLabel8);

        btn_encryptkey = new javax.swing.JButton("Encrypt Secret Key");
        btn_encryptkey.setBounds(20, 448, 200, 30);
        btn_encryptkey.addActionListener(evt -> btn_encryptkeyActionPerformed(evt));
        getContentPane().add(btn_encryptkey);

        jLabel9 = new javax.swing.JLabel("→ tạo khóa DES, lưu data_lab4\\B.txt");
        jLabel9.setBounds(230, 452, 300, 22);
        getContentPane().add(jLabel9);

        jLabel10 = new javax.swing.JLabel("Khóa DES (HEX):");
        jLabel10.setBounds(20, 488, 120, 22);
        getContentPane().add(jLabel10);

        txt_deskey = new javax.swing.JTextField("");
        txt_deskey.setEditable(false);
        txt_deskey.setBounds(140, 485, 200, 28);
        getContentPane().add(txt_deskey);

        lbl_status = new javax.swing.JLabel("Sẵn sàng.");
        lbl_status.setBounds(20, 522, 600, 36);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(640, 570));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            PublicKey aliceKey = LocalExchange.loadPublicKey("A.pub");
            myKeys = CryptoUtil.generateDhKeyPair(aliceKey); // Bob dùng CÙNG p, g của Alice
            LocalExchange.savePublicKey("B.pub", myKeys.getPublic());
            txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
            txt_mykey.setCaretPosition(0);
            secret = null;
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");
            lbl_status.setText("<html>Đã tạo khóa Bob, lưu " + LocalExchange.path("B.pub") + " "
                    + HistoryDao.tryInsert("Bob", "GENERATE_KEY", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "GENERATE_KEY", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_displayActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            peerKey = LocalExchange.loadPublicKey("A.pub");
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText(
                    "Đã đọc khóa công khai của Alice. " + HistoryDao.tryInsert("Bob", "READ_A.PUB", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_secretActionPerformed(java.awt.event.ActionEvent evt) {
        if (myKeys == null || peerKey == null) {
            JOptionPane.showMessageDialog(this, "Cần bấm Bob's Key Generate và Alice's Key Display trước.");
            return;
        }
        try {
            secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);
            txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
            lbl_status.setText("Bí mật chung " + secret.length + " byte. "
                    + HistoryDao.tryInsert("Bob", "MAKE_SECRET", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "MAKE_SECRET", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptkeyActionPerformed(java.awt.event.ActionEvent evt) {
        if (secret == null) {
            JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
            return;
        }
        try {
            String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
            LocalExchange.saveText("B.txt", desKey);
            txt_deskey.setText(desKey);
            lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("B.txt") + " "
                    + HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Bob().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton btn_generate;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_mykey;
    private javax.swing.JButton btn_display;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txt_peerkey;
    private javax.swing.JButton btn_secret;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea txt_secret;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JTextField txt_fingerprint;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JButton btn_encryptkey;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JTextField txt_deskey;
    private javax.swing.JLabel lbl_status;
}