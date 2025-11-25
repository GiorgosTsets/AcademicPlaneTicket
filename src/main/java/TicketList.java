import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TicketList extends javax.swing.JFrame {

    public TicketList() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TicketListPanel = new javax.swing.JPanel();
        TicketListLabel = new javax.swing.JLabel();
        IssuanceButton = new javax.swing.JButton();
        RefreshButton = new javax.swing.JButton();
        ExitButton = new javax.swing.JButton();
        ImportInfoButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        InfoTextArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        TicketListPanel.setBackground(new java.awt.Color(0, 255, 255));

        TicketListLabel.setBackground(new java.awt.Color(0, 0, 0));
        TicketListLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TicketListLabel.setForeground(new java.awt.Color(0, 0, 0));
        TicketListLabel.setText("Ticket List");

        IssuanceButton.setBackground(new java.awt.Color(0, 0, 0));
        IssuanceButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        IssuanceButton.setForeground(new java.awt.Color(255, 255, 255));
        IssuanceButton.setText("Issuance of a new ticket");
        IssuanceButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IssuanceButtonActionPerformed(evt);
            }
        });

        RefreshButton.setBackground(new java.awt.Color(0, 0, 0));
        RefreshButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        RefreshButton.setForeground(new java.awt.Color(255, 255, 255));
        RefreshButton.setText("Refresh");
        RefreshButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RefreshButtonActionPerformed(evt);
            }
        });

        ExitButton.setBackground(new java.awt.Color(0, 0, 0));
        ExitButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ExitButton.setForeground(new java.awt.Color(255, 255, 255));
        ExitButton.setText("Exit");
        ExitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitButtonActionPerformed(evt);
            }
        });

        ImportInfoButton.setBackground(new java.awt.Color(0, 0, 0));
        ImportInfoButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ImportInfoButton.setForeground(new java.awt.Color(255, 255, 255));
        ImportInfoButton.setText("IMPORT INFORMATION");
        ImportInfoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ImportInfoButtonActionPerformed(evt);
            }
        });

        InfoTextArea.setBackground(new java.awt.Color(0, 0, 0));
        InfoTextArea.setColumns(20);
        InfoTextArea.setForeground(new java.awt.Color(255, 255, 255));
        InfoTextArea.setRows(5);
        jScrollPane1.setViewportView(InfoTextArea);

        javax.swing.GroupLayout TicketListPanelLayout = new javax.swing.GroupLayout(TicketListPanel);
        TicketListPanel.setLayout(TicketListPanelLayout);
        TicketListPanelLayout.setHorizontalGroup(
            TicketListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, TicketListPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(TicketListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(TicketListPanelLayout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addGap(18, 18, 18)
                        .addGroup(TicketListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(ExitButton, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(RefreshButton))
                        .addGap(19, 19, 19))
                    .addGroup(TicketListPanelLayout.createSequentialGroup()
                        .addComponent(ImportInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(IssuanceButton, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 18, Short.MAX_VALUE))))
            .addGroup(TicketListPanelLayout.createSequentialGroup()
                .addGap(166, 166, 166)
                .addComponent(TicketListLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        TicketListPanelLayout.setVerticalGroup(
            TicketListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TicketListPanelLayout.createSequentialGroup()
                .addComponent(TicketListLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(TicketListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ImportInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IssuanceButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(TicketListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(TicketListPanelLayout.createSequentialGroup()
                        .addGap(0, 260, Short.MAX_VALUE)
                        .addComponent(RefreshButton, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(ExitButton, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(TicketListPanelLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TicketListPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TicketListPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void IssuanceButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IssuanceButtonActionPerformed
        new NewTicket().setVisible(true);
    }//GEN-LAST:event_IssuanceButtonActionPerformed

    private void ExitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitButtonActionPerformed
        setVisible(false);
    }//GEN-LAST:event_ExitButtonActionPerformed

    private void ImportInfoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ImportInfoButtonActionPerformed
        //Read the file of tickets information and print the details
        try {
            String textLine;
            FileReader fr = new FileReader("TicketInformation.txt"); 
            BufferedReader reader = new BufferedReader(fr);
            while ((textLine = reader.readLine()) != null) {
                textLine = reader.readLine();
                InfoTextArea.read(reader, "InfoTextArea");
            }
        } catch (IOException ioe) {

        }
    }//GEN-LAST:event_ImportInfoButtonActionPerformed

    private void RefreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RefreshButtonActionPerformed
        //Read and refresh the file of tickets information and print the details
        try {
            String textLine;
            FileReader fr = new FileReader("TicketInformation.txt");
            BufferedReader reader = new BufferedReader(fr);
            while ((textLine = reader.readLine()) != null) {
                textLine = reader.readLine();
                InfoTextArea.read(reader, "InfoTextArea");
            }
        } catch (IOException ioe) {

        }
    }//GEN-LAST:event_RefreshButtonActionPerformed

   
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TicketList.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TicketList.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TicketList.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TicketList.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

 
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TicketList().setVisible(true);
            }
        });
        
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ExitButton;
    private javax.swing.JButton ImportInfoButton;
    private javax.swing.JTextArea InfoTextArea;
    private javax.swing.JButton IssuanceButton;
    private javax.swing.JButton RefreshButton;
    private javax.swing.JLabel TicketListLabel;
    private javax.swing.JPanel TicketListPanel;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
