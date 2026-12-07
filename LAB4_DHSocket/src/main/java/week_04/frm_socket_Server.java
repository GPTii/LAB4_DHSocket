package week_04;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class frm_socket_Server extends javax.swing.JFrame {

    private ServerWorker worker; // server chạy ở luồng nền

    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    /** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */
    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Socket Server - DH + AES-GCM");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 640, 34);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Port:");
        jLabel2.setBounds(20, 55, 60, 22);
        getContentPane().add(jLabel2);

        txt_port = new javax.swing.JTextField("12345");
        txt_port.setBounds(80, 52, 100, 28);
        getContentPane().add(txt_port);

        btn_start = new javax.swing.JButton("Start");
        btn_start.setBounds(190, 51, 100, 30);
        btn_start.addActionListener(evt -> btn_startActionPerformed(evt));
        getContentPane().add(btn_start);

        btn_stop = new javax.swing.JButton("Stop");
        btn_stop.setBounds(300, 51, 100, 30);
        btn_stop.addActionListener(evt -> btn_stopActionPerformed(evt));
        getContentPane().add(btn_stop);

        jLabel3 = new javax.swing.JLabel("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã");
        jLabel3.setBounds(20, 92, 640, 22);
        getContentPane().add(jLabel3);

        txt_log = new javax.swing.JTextArea();
        txt_log.setLineWrap(true);
        txt_log.setRows(3);
        txt_log.setEditable(false);
        jScrollPane1 = new javax.swing.JScrollPane(txt_log);
        jScrollPane1.setBounds(20, 117, 640, 260);
        getContentPane().add(jScrollPane1);

        lbl_status = new javax.swing.JLabel("Server chưa chạy.");
        lbl_status.setBounds(20, 387, 640, 24);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 425));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_startActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            worker = new ServerWorker(port, this::log);
            worker.start();
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            lbl_status.setText(
                    "Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_stopActionPerformed(java.awt.event.ActionEvent evt) {
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txt_port;
    private javax.swing.JButton btn_start;
    private javax.swing.JButton btn_stop;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_log;
    private javax.swing.JLabel lbl_status;
}