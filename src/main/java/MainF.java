import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MainF extends javax.swing.JFrame {

    public MainF() {
        initComponents();
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                //Message for exit
                int x=JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "close", 
                        JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
                //close window and exit
                if(x==JOptionPane.YES_OPTION){
                    e.getWindow().dispose(); //close only this window
                    System.out.println("Closed");
                }
            }
            
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MainWindowPanel = new javax.swing.JPanel();
        TittleLabel = new javax.swing.JLabel();
        TicketIssuanceButton = new javax.swing.JButton();
        TicketListButton = new javax.swing.JButton();
        AboutButton = new javax.swing.JButton();
        ExitButton = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        TicketsMenu = new javax.swing.JMenu();
        TicketIssuanceMenuItem = new javax.swing.JMenuItem();
        TicketListMenuItem = new javax.swing.JMenuItem();
        ExitMenuItem = new javax.swing.JMenuItem();
        HelpMenu = new javax.swing.JMenu();
        jMenuItem4 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        MainWindowPanel.setBackground(new java.awt.Color(0, 153, 255));

        TittleLabel.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        TittleLabel.setForeground(new java.awt.Color(255, 255, 255));
        TittleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TittleLabel.setText("Ticket Book");

        TicketIssuanceButton.setBackground(new java.awt.Color(51, 51, 51));
        TicketIssuanceButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        TicketIssuanceButton.setForeground(new java.awt.Color(255, 255, 255));
        TicketIssuanceButton.setText("Ticket Issuance");
        TicketIssuanceButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TicketIssuanceButtonActionPerformed(evt);
            }
        });

        TicketListButton.setBackground(new java.awt.Color(51, 51, 51));
        TicketListButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        TicketListButton.setForeground(new java.awt.Color(255, 255, 255));
        TicketListButton.setText("Ticket List");
        TicketListButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TicketListButtonActionPerformed(evt);
            }
        });

        AboutButton.setBackground(new java.awt.Color(51, 51, 51));
        AboutButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        AboutButton.setForeground(new java.awt.Color(255, 255, 255));
        AboutButton.setText("About");
        AboutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AboutButtonActionPerformed(evt);
            }
        });

        ExitButton.setBackground(new java.awt.Color(51, 51, 51));
        ExitButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        ExitButton.setForeground(new java.awt.Color(255, 255, 255));
        ExitButton.setText("Exit");
        ExitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout MainWindowPanelLayout = new javax.swing.GroupLayout(MainWindowPanel);
        MainWindowPanel.setLayout(MainWindowPanelLayout);
        MainWindowPanelLayout.setHorizontalGroup(
            MainWindowPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainWindowPanelLayout.createSequentialGroup()
                .addContainerGap(121, Short.MAX_VALUE)
                .addGroup(MainWindowPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MainWindowPanelLayout.createSequentialGroup()
                        .addComponent(TittleLabel)
                        .addGap(138, 138, 138))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MainWindowPanelLayout.createSequentialGroup()
                        .addComponent(TicketIssuanceButton, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(117, 117, 117))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MainWindowPanelLayout.createSequentialGroup()
                        .addComponent(TicketListButton, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(143, 143, 143))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MainWindowPanelLayout.createSequentialGroup()
                        .addGroup(MainWindowPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(AboutButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ExitButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(166, 166, 166))))
        );
        MainWindowPanelLayout.setVerticalGroup(
            MainWindowPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainWindowPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TittleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TicketIssuanceButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(TicketListButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AboutButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ExitButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        TicketsMenu.setText("Tickets");
        TicketsMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TicketsMenuActionPerformed(evt);
            }
        });

        TicketIssuanceMenuItem.setText("Ticket Issuance");
        TicketIssuanceMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TicketIssuanceMenuItemActionPerformed(evt);
            }
        });
        TicketsMenu.add(TicketIssuanceMenuItem);

        TicketListMenuItem.setText("Ticket List");
        TicketListMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TicketListMenuItemActionPerformed(evt);
            }
        });
        TicketsMenu.add(TicketListMenuItem);

        ExitMenuItem.setText("Exit");
        ExitMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitMenuItemActionPerformed(evt);
            }
        });
        TicketsMenu.add(ExitMenuItem);

        jMenuBar1.add(TicketsMenu);

        HelpMenu.setText("Help");

        jMenuItem4.setText("About");
        jMenuItem4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem4ActionPerformed(evt);
            }
        });
        HelpMenu.add(jMenuItem4);

        jMenuBar1.add(HelpMenu);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainWindowPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainWindowPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TicketIssuanceButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TicketIssuanceButtonActionPerformed
        new NewTicket().setVisible(true); //show NewTicket Frame 
    }//GEN-LAST:event_TicketIssuanceButtonActionPerformed

    private void ExitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitButtonActionPerformed
       new ExitF().setVisible(true); //show Exit Frame
    }//GEN-LAST:event_ExitButtonActionPerformed

    private void AboutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AboutButtonActionPerformed
        new AboutF().setVisible(true); //show About Frame
    }//GEN-LAST:event_AboutButtonActionPerformed

    private void TicketListButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TicketListButtonActionPerformed
        new TicketList().setVisible(true); //show TicketList Frame
    }//GEN-LAST:event_TicketListButtonActionPerformed

    private void TicketsMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TicketsMenuActionPerformed

    }//GEN-LAST:event_TicketsMenuActionPerformed

    private void TicketIssuanceMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TicketIssuanceMenuItemActionPerformed
        new NewTicket().setVisible(true); //show NewTicket Frame
    }//GEN-LAST:event_TicketIssuanceMenuItemActionPerformed

    private void TicketListMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TicketListMenuItemActionPerformed
        new TicketList().setVisible(true); //show TicketList Frame
    }//GEN-LAST:event_TicketListMenuItemActionPerformed

    private void ExitMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitMenuItemActionPerformed
        new ExitF().setVisible(true);//show Exit Frame
    }//GEN-LAST:event_ExitMenuItemActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
        new AboutF().setVisible(true);//show About Frame
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    public static void main(String args[]) {
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainF().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AboutButton;
    private javax.swing.JButton ExitButton;
    private javax.swing.JMenuItem ExitMenuItem;
    private javax.swing.JMenu HelpMenu;
    private javax.swing.JPanel MainWindowPanel;
    private javax.swing.JButton TicketIssuanceButton;
    private javax.swing.JMenuItem TicketIssuanceMenuItem;
    private javax.swing.JButton TicketListButton;
    private javax.swing.JMenuItem TicketListMenuItem;
    private javax.swing.JMenu TicketsMenu;
    private javax.swing.JLabel TittleLabel;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem4;
    // End of variables declaration//GEN-END:variables
}
