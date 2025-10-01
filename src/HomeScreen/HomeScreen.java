package HomeScreen;

import static HomeScreen.TTinSan_List.danhSachSan;
import Loginandsignup.Login;
import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class HomeScreen extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HomeScreen.class.getName());
    private TableRowSorter<TableModel> sorter;
    private java.util.ArrayList<KhachHang> danhSachKhachHang = new java.util.ArrayList<>();
    private javax.swing.table.TableRowSorter<javax.swing.table.TableModel> customerSorter;

    public HomeScreen() {
        initComponents();
        ((javax.swing.table.DefaultTableModel) tblStadium.getModel()).setRowCount(0);
        ((javax.swing.table.DefaultTableModel) tblCustomer.getModel()).setRowCount(0);
        setupHelpPanel();
        pnMain.removeAll();
        pnHeadder.removeAll();

        pnMain.setLayout(new java.awt.BorderLayout());

        pnHeadder.setLayout(new java.awt.BorderLayout());

        pnHeadder.add(pnMENU, java.awt.BorderLayout.WEST);

        pnHeadder.add(jLabel2, java.awt.BorderLayout.CENTER);

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        pnMenu.setPreferredSize(new Dimension(0, pnMenu.getHeight()));

        javax.swing.JPanel pnRight = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnRight.add(pnHeadder, java.awt.BorderLayout.NORTH);
        pnRight.add(pnCONTAINER, java.awt.BorderLayout.CENTER);

        pnMain.add(pnMenu, java.awt.BorderLayout.WEST);
        pnMain.add(pnRight, java.awt.BorderLayout.CENTER);

        cardLayout = new CardLayout();
        pnCONTAINER.setLayout(cardLayout);
        pnCONTAINER.add(pnHome, "Home");
        pnCONTAINER.add(pnStadium, "Stadium");
        pnCONTAINER.add(pnCustomer, "Customer");
        pnCONTAINER.add(pnHelp, "Help");
        pnCONTAINER.add(pnIntroduction, "Introduction");

        pnMain.revalidate();
        pnMain.repaint();
        sorter = new TableRowSorter<>(tblStadium.getModel());
        tblStadium.setRowSorter(sorter);
        customerSorter = new javax.swing.table.TableRowSorter<>(tblCustomer.getModel());
        tblCustomer.setRowSorter(customerSorter);

        cardLayout.show(pnCONTAINER, "Home");

    }

    private void setupHelpPanel() {
        jtpHelp.setContentType("text/html");
        jtpHelp.setEditable(false);

        String helpContent = "<html>"
                + "<body style='font-family: Arial; font-size: 12pt; padding: 15px;'>"
                + "<h1>Help & User Guide</h1>"
                + "<hr>"
                + "<h2>1. Stadium Management (Menu 'Stadium')</h2>"
                + "<p>This is where you manage all customer booking information.</p>"
                + "<ul>"
                + "<li><b>To Add:</b> Fill in all the required information in the form on the left and click the 'ADD' button.</li>"
                + "<li><b>To Edit:</b> Select a row in the table. The information will automatically populate the form. Modify the necessary details and click the 'Edit' button.</li>"
                + "<li><b>To Delete:</b> Select a row in the table and click the 'Delete' button. A confirmation dialog will appear.</li>"
                + "<li><b>Search & Sort:</b> Enter information into the search fields to filter the data, or click on a column header to sort.</li>"
                + "</ul>"
                + "<h2>2. Customer Management (Menu 'Customer')</h2>"
                + "<p>This section functions similarly to Stadium Management but is dedicated to managing customer information.</p>"
                + "<h2>3. Logout (Menu 'Logout')</h2>"
                + "<p>Click the 'Logout' item at the bottom of the menu and select 'Yes' in the confirmation dialog to return to the login screen.</p>"
                + "<br>"
                + "<p><i>For further assistance, please contact support.</i></p>"
                + "</body></html>";

       
        jtpHelp.setText(helpContent);


        jtpHelp.setCaretPosition(0);
    }
    int width = 200;
    int height = 800;
    CardLayout cardLayout;

    // phuong thuc mo menu
    void openMenuBar() {
        new Thread(() -> {
            for (int i = 0; i <= width; i++) {
                final int currentWidth = i;
                SwingUtilities.invokeLater(() -> {
                    pnMenu.setPreferredSize(new Dimension(currentWidth, height));
                    pnMain.revalidate();
                });

                try {
                    Thread.sleep(1);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }
        }).start();
    }

    // phuong thuc dong menu
    void closeMenuBar() {
        new Thread(() -> {
            for (int i = width; i >= 0; i--) { // Dùng biến 'width' đã khai báo
                final int currentWidth = i;
                SwingUtilities.invokeLater(() -> {
                    pnMenu.setPreferredSize(new Dimension(currentWidth, height));
                    pnMain.revalidate(); // Yêu cầu container cha (pnMain) sắp xếp lại
                });

                try {
                    Thread.sleep(1); // Giảm thời gian sleep để mượt hơn
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }
        }).start();
    }

    private void updateRowNumbers() {
        DefaultTableModel model = (DefaultTableModel) tblStadium.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            model.setValueAt(i + 1, i, 0); // Cập nhật cột 0 (STT) với giá trị i+1
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnMenu = new javax.swing.JPanel();
        lblHome = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        lblStadium = new javax.swing.JLabel();
        lblHelp = new javax.swing.JLabel();
        lblIntroduction = new javax.swing.JLabel();
        lblLogout = new javax.swing.JLabel();
        closeMenu = new javax.swing.JLabel();
        lblCustomer = new javax.swing.JLabel();
        pnMain = new javax.swing.JPanel();
        pnMENU = new javax.swing.JPanel();
        lblOpenMenu = new javax.swing.JLabel();
        pnHeadder = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        pnCONTAINER = new javax.swing.JPanel();
        pnHome = new javax.swing.JPanel();
        lblHeadder = new javax.swing.JLabel();
        pnIntroduction = new javax.swing.JPanel();
        pnCustomer = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        txtFullNameCustomer = new javax.swing.JTextField();
        txtPhoneNumberCustomer = new javax.swing.JTextField();
        txtAddress = new javax.swing.JTextField();
        btnAddCustomer = new javax.swing.JButton();
        btnEditCustomer = new javax.swing.JButton();
        btnDeleteCustomer = new javax.swing.JButton();
        btnCancelCustomer = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCustomer = new javax.swing.JTable();
        pnHelp = new javax.swing.JPanel();
        helpScrollPane = new javax.swing.JScrollPane();
        jtpHelp = new javax.swing.JTextPane();
        pnStadium = new javax.swing.JPanel();
        lblThongTinSan = new javax.swing.JLabel();
        lblHoTenNguoiDat = new javax.swing.JLabel();
        lblSDT = new javax.swing.JLabel();
        lblLoaiSan = new javax.swing.JLabel();
        lblTimeDay = new javax.swing.JLabel();
        lblTime = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        txtPhoneNumber = new javax.swing.JTextField();
        txtTimeDay = new javax.swing.JTextField();
        txtRentalHours = new javax.swing.JTextField();
        btnNhapTTSan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblStadium = new javax.swing.JTable();
        btnSearchByPhoneNumber = new javax.swing.JButton();
        btnSearchByFullName = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        cboTypeOfField = new javax.swing.JComboBox<>();

        pnMenu.setBackground(new java.awt.Color(0, 102, 102));
        pnMenu.setMaximumSize(new java.awt.Dimension(200, 800));
        pnMenu.setPreferredSize(new java.awt.Dimension(200, 800));

        lblHome.setBackground(new java.awt.Color(255, 255, 255));
        lblHome.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHome.setForeground(new java.awt.Color(255, 255, 255));
        lblHome.setText("Home");
        lblHome.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblHomeMouseClicked(evt);
            }
        });

        lblStadium.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblStadium.setForeground(new java.awt.Color(255, 255, 255));
        lblStadium.setText("Stadium");
        lblStadium.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblStadiumMouseClicked(evt);
            }
        });

        lblHelp.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHelp.setForeground(new java.awt.Color(255, 255, 255));
        lblHelp.setText("Help");
        lblHelp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblHelpMouseClicked(evt);
            }
        });

        lblIntroduction.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblIntroduction.setForeground(new java.awt.Color(255, 255, 255));
        lblIntroduction.setText("Introduction");
        lblIntroduction.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblIntroductionMouseClicked(evt);
            }
        });

        lblLogout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblLogout.setForeground(new java.awt.Color(255, 255, 255));
        lblLogout.setText("Logout");
        lblLogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLogoutMouseClicked(evt);
            }
        });

        closeMenu.setText("Tat");
        closeMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                closeMenuMouseClicked(evt);
            }
        });

        lblCustomer.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCustomer.setForeground(new java.awt.Color(255, 255, 255));
        lblCustomer.setText("Customer");
        lblCustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblCustomerMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pnMenuLayout = new javax.swing.GroupLayout(pnMenu);
        pnMenu.setLayout(pnMenuLayout);
        pnMenuLayout.setHorizontalGroup(
            pnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(lblHelp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblIntroduction, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
            .addComponent(lblLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnMenuLayout.createSequentialGroup()
                .addGroup(pnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnMenuLayout.createSequentialGroup()
                        .addComponent(closeMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(pnMenuLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator1)
                            .addComponent(lblCustomer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblStadium, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblHome, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE))))
                .addContainerGap())
        );
        pnMenuLayout.setVerticalGroup(
            pnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnMenuLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(closeMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(115, 115, 115)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblHome)
                .addGap(94, 94, 94)
                .addComponent(lblStadium)
                .addGap(119, 119, 119)
                .addComponent(lblCustomer)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 136, Short.MAX_VALUE)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblHelp)
                .addGap(32, 32, 32)
                .addComponent(lblIntroduction)
                .addGap(29, 29, 29)
                .addComponent(lblLogout)
                .addGap(31, 31, 31))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Phần Mềm Quản Lý Sân Bóng");
        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(1000, 800));

        pnMain.setBackground(new java.awt.Color(255, 255, 255));
        pnMain.setMaximumSize(new java.awt.Dimension(1000, 800));
        pnMain.setMinimumSize(new java.awt.Dimension(500, 400));
        pnMain.setPreferredSize(new java.awt.Dimension(1000, 800));

        pnMENU.setMaximumSize(new java.awt.Dimension(100, 100));

        lblOpenMenu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblOpenMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/menu (2).png"))); // NOI18N
        lblOpenMenu.setAlignmentX(0.5F);
        lblOpenMenu.setPreferredSize(new java.awt.Dimension(100, 100));
        lblOpenMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblOpenMenuMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pnMENULayout = new javax.swing.GroupLayout(pnMENU);
        pnMENU.setLayout(pnMENULayout);
        pnMENULayout.setHorizontalGroup(
            pnMENULayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnMENULayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblOpenMenu, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnMENULayout.setVerticalGroup(
            pnMENULayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnMENULayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblOpenMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnHeadder.setMaximumSize(new java.awt.Dimension(950, 100));
        pnHeadder.setPreferredSize(new java.awt.Dimension(900, 100));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("Football Field Management Software");

        javax.swing.GroupLayout pnHeadderLayout = new javax.swing.GroupLayout(pnHeadder);
        pnHeadder.setLayout(pnHeadderLayout);
        pnHeadderLayout.setHorizontalGroup(
            pnHeadderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnHeadderLayout.createSequentialGroup()
                .addContainerGap(251, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 448, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(236, 236, 236))
        );
        pnHeadderLayout.setVerticalGroup(
            pnHeadderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnHeadderLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jLabel2)
                .addContainerGap(44, Short.MAX_VALUE))
        );

        pnCONTAINER.setPreferredSize(new java.awt.Dimension(1000, 700));
        pnCONTAINER.setLayout(new java.awt.CardLayout());

        pnHome.setPreferredSize(new java.awt.Dimension(1000, 700));

        lblHeadder.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblHeadder.setText("Football Field Management Software");

        javax.swing.GroupLayout pnHomeLayout = new javax.swing.GroupLayout(pnHome);
        pnHome.setLayout(pnHomeLayout);
        pnHomeLayout.setHorizontalGroup(
            pnHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnHomeLayout.createSequentialGroup()
                .addContainerGap(193, Short.MAX_VALUE)
                .addComponent(lblHeadder)
                .addGap(185, 185, 185))
        );
        pnHomeLayout.setVerticalGroup(
            pnHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnHomeLayout.createSequentialGroup()
                .addGap(231, 231, 231)
                .addComponent(lblHeadder, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(408, Short.MAX_VALUE))
        );

        pnCONTAINER.add(pnHome, "card2");

        javax.swing.GroupLayout pnIntroductionLayout = new javax.swing.GroupLayout(pnIntroduction);
        pnIntroduction.setLayout(pnIntroductionLayout);
        pnIntroductionLayout.setHorizontalGroup(
            pnIntroductionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1000, Short.MAX_VALUE)
        );
        pnIntroductionLayout.setVerticalGroup(
            pnIntroductionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );

        pnCONTAINER.add(pnIntroduction, "card5");

        pnCustomer.setPreferredSize(new java.awt.Dimension(1000, 700));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("customer information");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("ID");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Full Name");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Phone Number");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Address");

        btnAddCustomer.setText("Add Customer");
        btnAddCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddCustomerActionPerformed(evt);
            }
        });

        btnEditCustomer.setText("Edit Customer");
        btnEditCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditCustomerActionPerformed(evt);
            }
        });

        btnDeleteCustomer.setText("Delete Customer");
        btnDeleteCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteCustomerActionPerformed(evt);
            }
        });

        btnCancelCustomer.setText("Cancel");
        btnCancelCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelCustomerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(122, 122, 122))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(97, 97, 97)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtFullNameCustomer, javax.swing.GroupLayout.DEFAULT_SIZE, 266, Short.MAX_VALUE)
                                    .addComponent(txtPhoneNumberCustomer)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtID, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAddress, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnAddCustomer)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 128, Short.MAX_VALUE)
                                .addComponent(btnDeleteCustomer)
                                .addGap(80, 80, 80))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnEditCustomer)
                                .addGap(130, 130, 130)
                                .addComponent(btnCancelCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addComponent(jLabel7)
                .addGap(51, 51, 51)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFullNameCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(32, 32, 32)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPhoneNumberCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(56, 56, 56)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddCustomer)
                    .addComponent(btnDeleteCustomer))
                .addGap(42, 42, 42)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditCustomer)
                    .addComponent(btnCancelCustomer))
                .addContainerGap(194, Short.MAX_VALUE))
        );

        tblCustomer.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Full Name", "Phone Number", "Address"
            }
        ));
        tblCustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCustomerMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblCustomer);

        javax.swing.GroupLayout pnCustomerLayout = new javax.swing.GroupLayout(pnCustomer);
        pnCustomer.setLayout(pnCustomerLayout);
        pnCustomerLayout.setHorizontalGroup(
            pnCustomerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnCustomerLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 478, Short.MAX_VALUE))
        );
        pnCustomerLayout.setVerticalGroup(
            pnCustomerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnCustomerLayout.createSequentialGroup()
                .addGroup(pnCustomerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 22, Short.MAX_VALUE))
        );

        pnCONTAINER.add(pnCustomer, "card6");

        pnHelp.setLayout(new java.awt.BorderLayout());

        helpScrollPane.setViewportView(jtpHelp);

        pnHelp.add(helpScrollPane, java.awt.BorderLayout.CENTER);

        pnCONTAINER.add(pnHelp, "card8");

        pnStadium.setPreferredSize(new java.awt.Dimension(1000, 700));

        lblThongTinSan.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblThongTinSan.setText("Stadium Information");

        lblHoTenNguoiDat.setText("Full Name");

        lblSDT.setText("Phone Number");

        lblLoaiSan.setText("Type Of Field(5 / 7)");

        lblTimeDay.setText("Hour / day of field rental");

        lblTime.setText("Rental Hours");

        txtFullName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFullNameActionPerformed(evt);
            }
        });

        btnNhapTTSan.setText("ADD");
        btnNhapTTSan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNhapTTSanActionPerformed(evt);
            }
        });

        tblStadium.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Full Name", "Number Phone", "Type Of Field", "Hour / Day Of Field Rental", "Rental Hours", "rental price"
            }
        ));
        tblStadium.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblStadiumMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblStadium);

        btnSearchByPhoneNumber.setText("Search By Phone Number");
        btnSearchByPhoneNumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchByPhoneNumberActionPerformed(evt);
            }
        });

        btnSearchByFullName.setText("Search By Full Name");
        btnSearchByFullName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchByFullNameActionPerformed(evt);
            }
        });

        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnEdit.setText("Edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnCancel.setText("Cancel");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        cboTypeOfField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Stadium Five", "Stadium Seven" }));
        cboTypeOfField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTypeOfFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnStadiumLayout = new javax.swing.GroupLayout(pnStadium);
        pnStadium.setLayout(pnStadiumLayout);
        pnStadiumLayout.setHorizontalGroup(
            pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnStadiumLayout.createSequentialGroup()
                .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnStadiumLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSDT, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblHoTenNguoiDat, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblLoaiSan, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTimeDay)
                            .addComponent(lblTime, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtPhoneNumber, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cboTypeOfField, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtTimeDay, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtRentalHours, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFullName))
                        .addGap(45, 45, 45))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnStadiumLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnSearchByFullName, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnEdit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSearchByPhoneNumber, javax.swing.GroupLayout.DEFAULT_SIZE, 207, Short.MAX_VALUE))
                        .addGap(27, 27, 27))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnStadiumLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnStadiumLayout.createSequentialGroup()
                                .addComponent(btnNhapTTSan, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(74, 74, 74))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnStadiumLayout.createSequentialGroup()
                                .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(78, 78, 78))))
                    .addGroup(pnStadiumLayout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(lblThongTinSan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 551, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnStadiumLayout.setVerticalGroup(
            pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnStadiumLayout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addComponent(lblThongTinSan)
                .addGap(60, 60, 60)
                .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHoTenNguoiDat)
                    .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSDT)
                    .addComponent(txtPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLoaiSan)
                    .addComponent(cboTypeOfField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimeDay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTimeDay))
                .addGap(18, 18, 18)
                .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTime)
                    .addComponent(txtRentalHours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(48, 48, 48)
                .addComponent(btnNhapTTSan)
                .addGap(32, 32, 32)
                .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEdit)
                    .addComponent(btnSearchByFullName))
                .addGap(18, 18, 18)
                .addGroup(pnStadiumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSearchByPhoneNumber)
                    .addComponent(btnDelete))
                .addGap(18, 18, 18)
                .addComponent(btnCancel)
                .addContainerGap(144, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
        );

        pnCONTAINER.add(pnStadium, "card3");

        javax.swing.GroupLayout pnMainLayout = new javax.swing.GroupLayout(pnMain);
        pnMain.setLayout(pnMainLayout);
        pnMainLayout.setHorizontalGroup(
            pnMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnMainLayout.createSequentialGroup()
                .addComponent(pnCONTAINER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnMainLayout.createSequentialGroup()
                .addComponent(pnMENU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnHeadder, javax.swing.GroupLayout.PREFERRED_SIZE, 935, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59))
        );
        pnMainLayout.setVerticalGroup(
            pnMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnMainLayout.createSequentialGroup()
                .addGroup(pnMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnMENU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnMainLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnHeadder, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12)
                .addComponent(pnCONTAINER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(pnMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void lblOpenMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblOpenMenuMouseClicked
        openMenuBar();

    }//GEN-LAST:event_lblOpenMenuMouseClicked

    private void closeMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMenuMouseClicked
        closeMenuBar();
    }//GEN-LAST:event_closeMenuMouseClicked

    private void lblHomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblHomeMouseClicked
        cardLayout.show(pnCONTAINER, "Home");
        closeMenuBar();
    }//GEN-LAST:event_lblHomeMouseClicked

    private void lblStadiumMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblStadiumMouseClicked
        cardLayout.show(pnCONTAINER, "Stadium");
        closeMenuBar();
    }//GEN-LAST:event_lblStadiumMouseClicked

    private void lblCustomerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCustomerMouseClicked
        cardLayout.show(pnCONTAINER, "Customer");
        closeMenuBar();
    }//GEN-LAST:event_lblCustomerMouseClicked

    private void lblHelpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblHelpMouseClicked
        cardLayout.show(pnCONTAINER, "Help");
        closeMenuBar();
    }//GEN-LAST:event_lblHelpMouseClicked

    private void lblIntroductionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblIntroductionMouseClicked
        cardLayout.show(pnCONTAINER, "Introduction");
        closeMenuBar();
    }//GEN-LAST:event_lblIntroductionMouseClicked

    private void lblLogoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLogoutMouseClicked
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out??",
                "Confirm logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {

            this.dispose();
            Login loginFrame = new Login();
            loginFrame.setVisible(true);
        }
    }//GEN-LAST:event_lblLogoutMouseClicked

    private void txtFullNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFullNameActionPerformed

    }//GEN-LAST:event_txtFullNameActionPerformed

    private double tinhGiaThue(String loaiSan) {
        if (loaiSan.equals("Stadium Five")) {
            return 250.0;
        } else if (loaiSan.equals("Stadium Seven")) {
            return 350.0;
        }
        return 0.0;
    }
    private void btnNhapTTSanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNhapTTSanActionPerformed
        try {
            String hoTen = txtFullName.getText().trim();
            String sdt = txtPhoneNumber.getText().trim();
            String loai = cboTypeOfField.getSelectedItem().toString();
            String ngaygioThueSan = txtTimeDay.getText().trim();
            int thoiGian = Integer.parseInt(txtRentalHours.getText().trim());

            if (hoTen.isEmpty() || sdt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your full name and phone number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            double giaMoiGio = tinhGiaThue(loai);
            double giaThue = giaMoiGio * thoiGian;

            ThongTinSan san = new ThongTinSan(hoTen, sdt, loai, ngaygioThueSan, thoiGian, giaThue);
            danhSachSan.add(san);

            DefaultTableModel model = (DefaultTableModel) tblStadium.getModel();
            Object[] rowData = {
                model.getRowCount() + 1,
                san.getFullName(),
                san.getSdt(),
                san.getLoaiSan(),
                san.getNgayGioThueSan(),
                san.getSoGioThue(),
                san.getGiaThue()
            };
            model.addRow(rowData);

            btnCancelActionPerformed(null);
            JOptionPane.showMessageDialog(this, "Information added successfully!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "The number of rental hours must be a number!", "Data Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error when adding data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnNhapTTSanActionPerformed


    private void btnSearchByPhoneNumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchByPhoneNumberActionPerformed
        String sdt = txtPhoneNumber.getText().trim();
        if (sdt.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter(sdt, 2));
        }
    }//GEN-LAST:event_btnSearchByPhoneNumberActionPerformed

    private void btnSearchByFullNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchByFullNameActionPerformed
        String hoTen = txtFullName.getText().trim();
        if (hoTen.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + hoTen, 1));
        }
    }//GEN-LAST:event_btnSearchByFullNameActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int viewRow = tblStadium.getSelectedRow(); // Lấy index của dòng được chọn trên GIAO DIỆN
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.", "Notification", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this information?", "Confirm deletion", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            DefaultTableModel model = (DefaultTableModel) tblStadium.getModel();

            int modelRow = tblStadium.convertRowIndexToModel(viewRow);

            danhSachSan.remove(modelRow);
            model.removeRow(modelRow);

            updateRowNumbers();
            JOptionPane.showMessageDialog(this, "Deleted successfully!");
        }

    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        txtFullName.setText("");
        txtPhoneNumber.setText("");
        cboTypeOfField.setSelectedItem("");
        txtTimeDay.setText("");
        txtRentalHours.setText("");
        tblStadium.clearSelection();
        sorter.setRowFilter(null);
    }//GEN-LAST:event_btnCancelActionPerformed

    private void tblStadiumMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblStadiumMouseClicked
        int selectedRow = tblStadium.getSelectedRow();
        if (selectedRow != -1) {
            DefaultTableModel model = (DefaultTableModel) tblStadium.getModel();

            txtFullName.setText(model.getValueAt(selectedRow, 1).toString());
            txtPhoneNumber.setText(model.getValueAt(selectedRow, 2).toString());
            cboTypeOfField.setSelectedItem(model.getValueAt(selectedRow, 3).toString());
            txtTimeDay.setText(model.getValueAt(selectedRow, 4).toString());
            txtRentalHours.setText(model.getValueAt(selectedRow, 5).toString());
        }
    }//GEN-LAST:event_tblStadiumMouseClicked

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        int viewRow = tblStadium.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to edit.", "Notification", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            DefaultTableModel model = (DefaultTableModel) tblStadium.getModel();
            int modelRow = tblStadium.convertRowIndexToModel(viewRow);
            String hoTen = txtFullName.getText().trim();
            String sdt = txtPhoneNumber.getText().trim();
            String loai = cboTypeOfField.getSelectedItem().toString();
            String ngaygioThueSan = txtTimeDay.getText().trim();
            int thoiGian = Integer.parseInt(txtRentalHours.getText().trim());
            double giaMoiGio = tinhGiaThue(loai);
            double giaThue = giaMoiGio * thoiGian;

            model.setValueAt(hoTen, modelRow, 1);
            model.setValueAt(sdt, modelRow, 2);
            model.setValueAt(loai, modelRow, 3);
            model.setValueAt(ngaygioThueSan, modelRow, 4);
            model.setValueAt(thoiGian, modelRow, 5);
            model.setValueAt(giaThue, modelRow, 6);

            ThongTinSan san = danhSachSan.get(modelRow);
            san.setFullName(hoTen);
            san.setSdt(sdt);
            san.setLoaiSan(loai);
            san.setNgayGioThueSan(ngaygioThueSan);
            san.setSoGioThue(thoiGian);
            san.setGiaThue(giaThue);

            JOptionPane.showMessageDialog(this, "Updated successfully!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "The number of rental hours must be a number!", "Data Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void cboTypeOfFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTypeOfFieldActionPerformed

    }//GEN-LAST:event_cboTypeOfFieldActionPerformed

    private void btnEditCustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditCustomerActionPerformed
        int selectedRow = tblCustomer.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select the customer to edit!");
            return;
        }

        int modelRow = tblCustomer.convertRowIndexToModel(selectedRow);

        KhachHang kh = danhSachKhachHang.get(modelRow);
        kh.setTenKH(txtFullNameCustomer.getText());
        kh.setSdt(txtPhoneNumberCustomer.getText());
        kh.setDiaChi(txtAddress.getText());

        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblCustomer.getModel();
        model.setValueAt(kh.getTenKH(), modelRow, 1);
        model.setValueAt(kh.getSdt(), modelRow, 2);
        model.setValueAt(kh.getDiaChi(), modelRow, 3);

        JOptionPane.showMessageDialog(this, "Updated successfully!");
    }//GEN-LAST:event_btnEditCustomerActionPerformed

    private void btnDeleteCustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteCustomerActionPerformed
        int selectedRow = tblCustomer.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select the customer to delete!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this customer?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int modelRow = tblCustomer.convertRowIndexToModel(selectedRow);
            danhSachKhachHang.remove(modelRow);

            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblCustomer.getModel();
            model.removeRow(modelRow);
            btnDeleteCustomerActionPerformed(null);
        }
    }//GEN-LAST:event_btnDeleteCustomerActionPerformed

    private void tblCustomerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCustomerMouseClicked
        int selectedRow = tblCustomer.getSelectedRow();
        if (selectedRow != -1) {
            txtID.setText(tblCustomer.getValueAt(selectedRow, 0).toString());
            txtFullNameCustomer.setText(tblCustomer.getValueAt(selectedRow, 1).toString());
            txtPhoneNumberCustomer.setText(tblCustomer.getValueAt(selectedRow, 2).toString());
            txtAddress.setText(tblCustomer.getValueAt(selectedRow, 3).toString());
        }
    }//GEN-LAST:event_tblCustomerMouseClicked

    private void btnCancelCustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelCustomerActionPerformed
        txtID.setText("");
        txtFullNameCustomer.setText("");
        txtPhoneNumberCustomer.setText("");
        txtAddress.setText("");
        tblCustomer.clearSelection();
        customerSorter.setRowFilter(null);
        txtID.requestFocus();
    }//GEN-LAST:event_btnCancelCustomerActionPerformed

    private void btnAddCustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCustomerActionPerformed
        String ma = txtID.getText().trim();
        String ten = txtFullNameCustomer.getText().trim();
        String sdt = txtPhoneNumberCustomer.getText().trim();
        String diaChi = txtAddress.getText().trim();

        if (ma.isEmpty() || ten.isEmpty() || sdt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Code, Name, and Phone Number cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        KhachHang kh = new KhachHang(ma, ten, sdt, diaChi);
        danhSachKhachHang.add(kh);

        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblCustomer.getModel();
        model.addRow(new Object[]{kh.getMaKH(), kh.getTenKH(), kh.getSdt(), kh.getDiaChi()});

        btnCancelActionPerformed(null);
    }//GEN-LAST:event_btnAddCustomerActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddCustomer;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnCancelCustomer;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnDeleteCustomer;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnEditCustomer;
    private javax.swing.JButton btnNhapTTSan;
    private javax.swing.JButton btnSearchByFullName;
    private javax.swing.JButton btnSearchByPhoneNumber;
    private javax.swing.JComboBox<String> cboTypeOfField;
    private javax.swing.JLabel closeMenu;
    private javax.swing.JScrollPane helpScrollPane;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTextPane jtpHelp;
    private javax.swing.JLabel lblCustomer;
    private javax.swing.JLabel lblHeadder;
    private javax.swing.JLabel lblHelp;
    private javax.swing.JLabel lblHoTenNguoiDat;
    private javax.swing.JLabel lblHome;
    private javax.swing.JLabel lblIntroduction;
    private javax.swing.JLabel lblLoaiSan;
    private javax.swing.JLabel lblLogout;
    private javax.swing.JLabel lblOpenMenu;
    private javax.swing.JLabel lblSDT;
    private javax.swing.JLabel lblStadium;
    private javax.swing.JLabel lblThongTinSan;
    private javax.swing.JLabel lblTime;
    private javax.swing.JLabel lblTimeDay;
    private javax.swing.JPanel pnCONTAINER;
    private javax.swing.JPanel pnCustomer;
    private javax.swing.JPanel pnHeadder;
    private javax.swing.JPanel pnHelp;
    private javax.swing.JPanel pnHome;
    private javax.swing.JPanel pnIntroduction;
    private javax.swing.JPanel pnMENU;
    private javax.swing.JPanel pnMain;
    private javax.swing.JPanel pnMenu;
    private javax.swing.JPanel pnStadium;
    private javax.swing.JTable tblCustomer;
    private javax.swing.JTable tblStadium;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtFullNameCustomer;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtPhoneNumber;
    private javax.swing.JTextField txtPhoneNumberCustomer;
    private javax.swing.JTextField txtRentalHours;
    private javax.swing.JTextField txtTimeDay;
    // End of variables declaration//GEN-END:variables
}
