import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import javax.swing.JOptionPane;
        
public class NewTicket extends javax.swing.JFrame {

    public NewTicket() {
        initComponents();
        //function to get a random ID number
        RandomNumber();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        TicketIssuancePanel = new javax.swing.JPanel();
        TicketIssuanceLabel = new javax.swing.JLabel();
        TicketIDLabel = new javax.swing.JLabel();
        IssueDateLabel = new javax.swing.JLabel();
        NameLabel = new javax.swing.JLabel();
        ItineraryLabel = new javax.swing.JLabel();
        CostLabel = new javax.swing.JLabel();
        NameTextField = new javax.swing.JTextField();
        ItineraryComboBox = new javax.swing.JComboBox<>();
        CostComboBox = new javax.swing.JComboBox<>();
        BoardingTimeLabel = new javax.swing.JLabel();
        BoardingTimeComboBox = new javax.swing.JComboBox<>();
        SeatNumberLabel = new javax.swing.JLabel();
        SeatNumberComboBox = new javax.swing.JComboBox<>();
        GateLabel = new javax.swing.JLabel();
        GateComboBox = new javax.swing.JComboBox<>();
        GenderComboBox = new javax.swing.JComboBox<>();
        GenderLabel = new javax.swing.JLabel();
        SaveButton = new javax.swing.JButton();
        IssueDateSelectComboBox = new javax.swing.JComboBox<>();
        TicketIDTextField = new javax.swing.JTextField();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        TicketIssuancePanel.setBackground(new java.awt.Color(0, 153, 153));

        TicketIssuanceLabel.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        TicketIssuanceLabel.setForeground(new java.awt.Color(255, 255, 255));
        TicketIssuanceLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TicketIssuanceLabel.setText("TICKET ISSUANCE");

        TicketIDLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TicketIDLabel.setForeground(new java.awt.Color(255, 255, 255));
        TicketIDLabel.setText("Ticket ID");

        IssueDateLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        IssueDateLabel.setForeground(new java.awt.Color(255, 255, 255));
        IssueDateLabel.setText("Issue Date");

        NameLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        NameLabel.setForeground(new java.awt.Color(255, 255, 255));
        NameLabel.setText("Name");

        ItineraryLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        ItineraryLabel.setForeground(new java.awt.Color(255, 255, 255));
        ItineraryLabel.setText("Itinerary");

        CostLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        CostLabel.setForeground(new java.awt.Color(255, 255, 255));
        CostLabel.setText("Cost");

        NameTextField.setBackground(new java.awt.Color(0, 0, 0));
        NameTextField.setForeground(new java.awt.Color(255, 255, 255));
        NameTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NameTextFieldActionPerformed(evt);
            }
        });

        ItineraryComboBox.setBackground(new java.awt.Color(0, 0, 0));
        ItineraryComboBox.setForeground(new java.awt.Color(255, 255, 255));
        ItineraryComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Athens-London", "Athens-Berlin", "Athens-Madrid", "Athens-Torino", "Athens-Paris", "Athens-New York", "Athens-Milano", "Athens-Tokyo", "Athens-Moscow", "Athens-Brazil" }));

        CostComboBox.setBackground(new java.awt.Color(0, 0, 0));
        CostComboBox.setForeground(new java.awt.Color(255, 255, 255));
        CostComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "20,00€ Children", "30,00 € Classic", "50,00 € Premuim", "60,00 € Special" }));

        BoardingTimeLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        BoardingTimeLabel.setForeground(new java.awt.Color(255, 255, 255));
        BoardingTimeLabel.setText("Boarding Time");

        BoardingTimeComboBox.setBackground(new java.awt.Color(0, 0, 0));
        BoardingTimeComboBox.setForeground(new java.awt.Color(255, 255, 255));
        BoardingTimeComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "06:00", "12:00", "18:00", "24:00" }));

        SeatNumberLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        SeatNumberLabel.setForeground(new java.awt.Color(255, 255, 255));
        SeatNumberLabel.setText("Seat number");

        SeatNumberComboBox.setBackground(new java.awt.Color(0, 0, 0));
        SeatNumberComboBox.setForeground(new java.awt.Color(255, 255, 255));
        SeatNumberComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25" }));

        GateLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        GateLabel.setForeground(new java.awt.Color(255, 255, 255));
        GateLabel.setText("Gate");

        GateComboBox.setBackground(new java.awt.Color(0, 0, 0));
        GateComboBox.setForeground(new java.awt.Color(255, 255, 255));
        GateComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Gate A", "Gate B", "Gate C", "Gate D", "Gate E", "Gate F" }));

        GenderComboBox.setBackground(new java.awt.Color(0, 0, 0));
        GenderComboBox.setForeground(new java.awt.Color(255, 255, 255));
        GenderComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));

        GenderLabel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        GenderLabel.setForeground(new java.awt.Color(255, 255, 255));
        GenderLabel.setText("Gender");

        SaveButton.setBackground(new java.awt.Color(0, 0, 0));
        SaveButton.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        SaveButton.setForeground(new java.awt.Color(255, 255, 255));
        SaveButton.setText("Save Information");
        SaveButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveButtonActionPerformed(evt);
            }
        });

        IssueDateSelectComboBox.setBackground(new java.awt.Color(0, 0, 0));
        IssueDateSelectComboBox.setForeground(new java.awt.Color(255, 255, 255));
        IssueDateSelectComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "14/6/2021", "17/6/2021", "19/6/2021", "22/6/2021", "25/6/2021", "27/6/2021", "29/6/2021", "01/7/2021", "03/7/2021", "07/7/2021", "13/7/2021" }));

        TicketIDTextField.setEditable(false);
        TicketIDTextField.setBackground(new java.awt.Color(0, 0, 0));
        TicketIDTextField.setForeground(new java.awt.Color(255, 255, 255));
        TicketIDTextField.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                TicketIDTextFieldInputMethodTextChanged(evt);
            }
        });
        TicketIDTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TicketIDTextFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout TicketIssuancePanelLayout = new javax.swing.GroupLayout(TicketIssuancePanel);
        TicketIssuancePanel.setLayout(TicketIssuancePanelLayout);
        TicketIssuancePanelLayout.setHorizontalGroup(
            TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TicketIssuancePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(TicketIssuancePanelLayout.createSequentialGroup()
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(GenderLabel)
                            .addComponent(GateLabel))
                        .addGap(18, 18, 18)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(GateComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(GenderComboBox, 0, 1, Short.MAX_VALUE)))
                    .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, TicketIssuancePanelLayout.createSequentialGroup()
                            .addComponent(IssueDateLabel)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(IssueDateSelectComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, TicketIssuancePanelLayout.createSequentialGroup()
                            .addComponent(TicketIDLabel)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(TicketIDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, TicketIssuancePanelLayout.createSequentialGroup()
                            .addComponent(ItineraryLabel)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(ItineraryComboBox, 0, 1, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, TicketIssuancePanelLayout.createSequentialGroup()
                            .addComponent(SeatNumberLabel)
                            .addGap(18, 18, 18)
                            .addComponent(SeatNumberComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, TicketIssuancePanelLayout.createSequentialGroup()
                            .addComponent(NameLabel)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(NameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, TicketIssuancePanelLayout.createSequentialGroup()
                                .addComponent(CostLabel)
                                .addGap(18, 18, 18)
                                .addComponent(CostComboBox, 0, 1, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, TicketIssuancePanelLayout.createSequentialGroup()
                                .addComponent(BoardingTimeLabel)
                                .addGap(18, 18, 18)
                                .addComponent(BoardingTimeComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                .addComponent(SaveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, TicketIssuancePanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(TicketIssuanceLabel)
                .addGap(90, 90, 90))
        );
        TicketIssuancePanelLayout.setVerticalGroup(
            TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TicketIssuancePanelLayout.createSequentialGroup()
                .addComponent(TicketIssuanceLabel)
                .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(TicketIssuancePanelLayout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TicketIDLabel)
                            .addComponent(TicketIDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(NameLabel)
                            .addComponent(NameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(IssueDateLabel)
                            .addComponent(IssueDateSelectComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ItineraryLabel)
                            .addComponent(ItineraryComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CostLabel)
                            .addComponent(CostComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BoardingTimeLabel)
                            .addComponent(BoardingTimeComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(SeatNumberLabel)
                            .addComponent(SeatNumberComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(GateLabel)
                            .addComponent(GateComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(TicketIssuancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(GenderComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(GenderLabel)))
                    .addGroup(TicketIssuancePanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(SaveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TicketIssuancePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TicketIssuancePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SaveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveButtonActionPerformed
        setVisible(false);
        //Save the information of a new ticket into variables
        String TicketID = TicketIDTextField.getText();
        String Name = NameTextField.getText();
        String Itinerary = (String) ItineraryComboBox.getSelectedItem();
        String Cost = (String) CostComboBox.getSelectedItem();
        String IssueDate = (String) IssueDateSelectComboBox.getSelectedItem();
        String SeatNumber = (String) SeatNumberComboBox.getSelectedItem();
        String Gate = (String) GateComboBox.getSelectedItem();
        String Gender = (String) GenderComboBox.getSelectedItem();
        String BoardingTime = (String) BoardingTimeComboBox.getSelectedItem();
    //Write the details of a new ticket in a txt file named as TicketInformation
        try {
            FileWriter writer=new FileWriter("TicketInformation.txt",true);
            writer.write(TicketID+" "+Name+" "+Itinerary+" "+Cost+" "+IssueDate+" "+BoardingTime+" "+Gate+" "+SeatNumber+" ");
            writer.write(System.getProperty("line.separator")); // Change Line
            writer.close(); // close file
            //message for correct save of details
            JOptionPane.showMessageDialog(rootPane, "The information have been saved"); 

        } catch (IOException ex) {
            //message for error during the save of the details
            JOptionPane.showMessageDialog(rootPane, "Error"); 
        }
    }//GEN-LAST:event_SaveButtonActionPerformed

    private void TicketIDTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TicketIDTextFieldActionPerformed
        
    }//GEN-LAST:event_TicketIDTextFieldActionPerformed

    private void TicketIDTextFieldInputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_TicketIDTextFieldInputMethodTextChanged
       
    }//GEN-LAST:event_TicketIDTextFieldInputMethodTextChanged

    private void NameTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NameTextFieldActionPerformed
       
    }//GEN-LAST:event_NameTextFieldActionPerformed
    //function for getting a random IP number
    private void RandomNumber(){
        Random ran =new Random();
       int n=ran.nextInt(1000000)+1;
       String val= String.valueOf(n);
       TicketIDTextField.setText(val);
    }
    
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(NewTicket.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(NewTicket.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(NewTicket.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(NewTicket.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new NewTicket().setVisible(true);
            }
        });
        
       
       
       
     
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> BoardingTimeComboBox;
    private javax.swing.JLabel BoardingTimeLabel;
    private javax.swing.JComboBox<String> CostComboBox;
    private javax.swing.JLabel CostLabel;
    private javax.swing.JComboBox<String> GateComboBox;
    private javax.swing.JLabel GateLabel;
    private javax.swing.JComboBox<String> GenderComboBox;
    private javax.swing.JLabel GenderLabel;
    private javax.swing.JLabel IssueDateLabel;
    private javax.swing.JComboBox<String> IssueDateSelectComboBox;
    private javax.swing.JComboBox<String> ItineraryComboBox;
    private javax.swing.JLabel ItineraryLabel;
    private javax.swing.JLabel NameLabel;
    private javax.swing.JTextField NameTextField;
    private javax.swing.JButton SaveButton;
    private javax.swing.JComboBox<String> SeatNumberComboBox;
    private javax.swing.JLabel SeatNumberLabel;
    private javax.swing.JLabel TicketIDLabel;
    private javax.swing.JTextField TicketIDTextField;
    private javax.swing.JLabel TicketIssuanceLabel;
    private javax.swing.JPanel TicketIssuancePanel;
    private javax.swing.JButton jButton1;
    // End of variables declaration//GEN-END:variables
}
