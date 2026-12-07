package week_04;

import java.net.Socket;
import javax.swing.JOptionPane;

public class frm_socket_Client extends javax.swing.JFrame {

    private SocketProtocol.Channel channel; // null = chưa kết nối

    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Socket Client - DH + AES-GCM");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 640, 34);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Server IP:");
        jLabel2.setBounds(20, 55, 70, 22);
        getContentPane().add(jLabel2);

        txt_host = new javax.swing.JTextField("127.0.0.1");
        txt_host.setBounds(90, 52, 150, 28);
        getContentPane().add(txt_host);

        jLabel3 = new javax.swing.JLabel("Port:");
        jLabel3.setBounds(250, 55, 40, 22);
        getContentPane().add(jLabel3);

        txt_port = new javax.swing.JTextField("12345");
        txt_port.setBounds(290, 52, 80, 28);
        getContentPane().add(txt_port);

        btn_connect = new javax.swing.JButton("Connect");
        btn_connect.setBounds(380, 51, 110, 30);
        btn_connect.addActionListener(evt -> btn_connectActionPerformed(evt));
        getContentPane().add(btn_connect);

        btn_disconnect = new javax.swing.JButton("Disconnect");
        btn_disconnect.setBounds(500, 51, 120, 30);
        btn_disconnect.addActionListener(evt -> btn_disconnectActionPerformed(evt));
        getContentPane().add(btn_disconnect);

        jLabel4 = new javax.swing.JLabel("Thông điệp:");
        jLabel4.setBounds(20, 92, 640, 22);
        getContentPane().add(jLabel4);

        txt_message = new javax.swing.JTextArea();
        txt_message.setLineWrap(true);
        txt_message.setRows(3);
        jScrollPane1 = new javax.swing.JScrollPane(txt_message);
        jScrollPane1.setBounds(20, 117, 640, 70);
        getContentPane().add(jScrollPane1);

        btn_send = new javax.swing.JButton("Send to Server");
        btn_send.setBounds(20, 197, 160, 30);
        btn_send.addActionListener(evt -> btn_sendActionPerformed(evt));
        getContentPane().add(btn_send);

        jLabel5 = new javax.swing.JLabel("Nhật ký phía Client:");
        jLabel5.setBounds(20, 237, 640, 22);
        getContentPane().add(jLabel5);

        txt_log = new javax.swing.JTextArea();
        txt_log.setLineWrap(true);
        txt_log.setRows(3);
        txt_log.setEditable(false);
        jScrollPane2 = new javax.swing.JScrollPane(txt_log);
        jScrollPane2.setBounds(20, 262, 640, 130);
        getContentPane().add(jScrollPane2);

        lbl_status = new javax.swing.JLabel("Chưa kết nối.");
        lbl_status.setBounds(20, 402, 640, 24);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 440));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_connectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String host = txt_host.getText().trim();
            int port = Integer.parseInt(txt_port.getText().trim());
            Socket socket = new Socket(host, port);
            channel = SocketProtocol.client(socket); // bắt tay Diffie-Hellman
            txt_log.append(
                    "Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);
            lbl_status.setText(
                    "Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
            JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_sendActionPerformed(java.awt.event.ActionEvent evt) {
        String message = txt_message.getText();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
            return;
        }
        try {
            String ciphertext = channel.send(message);
            txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
            lbl_status.setText(
                    "Đã gửi " + message.length() + " ký tự. " + HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "SEND", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_disconnectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            channel.close();
        } catch (Exception ex) {
            // bỏ qua lỗi khi đóng
        }
        channel = null;
        txt_log.append("Đã ngắt kết nối.\n");
        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txt_host;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txt_port;
    private javax.swing.JButton btn_connect;
    private javax.swing.JButton btn_disconnect;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_message;
    private javax.swing.JButton btn_send;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txt_log;
    private javax.swing.JLabel lbl_status;
}