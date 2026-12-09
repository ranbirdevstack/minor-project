/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.medicalappointmentandprescription.ui.doctor;

import com.mycompany.medicalappointmentandprescription.dao.AppointmentDao;
import com.mycompany.medicalappointmentandprescription.dao.PatientDao;
import com.mycompany.medicalappointmentandprescription.dao.PrescriptionDao;

import com.mycompany.medicalappointmentandprescription.models.Appointment;
import com.mycompany.medicalappointmentandprescription.models.Patient;
import com.mycompany.medicalappointmentandprescription.models.Prescription;

import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;

import java.awt.Component;
import java.awt.event.ActionEvent;
/**
 *
 * @author ranbi
 */
public class ManagePrescriptionFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManagePrescriptionFrame.class.getName());
    private final int doctorId;
    private final AppointmentDashboardDoctorFrame parentFrame;

    private final AppointmentDao appointmentDao = new AppointmentDao();
    private final PatientDao patientDao = new PatientDao();
    private final PrescriptionDao prescriptionDao = new PrescriptionDao();

    private final DateTimeFormatter dateFormatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private DefaultTableModel tableModel;
    /**
     * Creates new form ManagePrescriptionDoctorFrame
     */
    public ManagePrescriptionFrame(AppointmentDashboardDoctorFrame parentFrame,int doctorId) {
        initComponents();
          this.parentFrame = parentFrame;
         this.doctorId = doctorId;
          setDefaultCloseOperation(DISPOSE_ON_CLOSE);
         setLocationRelativeTo(parentFrame);

         loadPrescriptionData();
    }
    private void loadPrescriptionData() {

    List<Appointment> appointments =
            appointmentDao.findByDoctorId(doctorId);

    tableModel = new DefaultTableModel(
            new Object[]{
                "Appointment ID",
                "Patient ID",
                "Patient Name",
                "Issue Date",
                "Action"
            }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 4;
        }
    };

    for (Appointment appointment : appointments) {

        Patient patient =
                patientDao.findByPatientId(appointment.getPatientId());

        if (patient == null) {
            continue;
        }

        Prescription prescription =
                prescriptionDao.findByAppointmentId(
                        appointment.getAppointmentId());

        String issueDate = "-";
        String action = "Create";

        if (prescription != null) {
            issueDate = prescription.getIssueDate().format(dateFormatter);
            action = "Detail";
        }

        tableModel.addRow(new Object[]{
            appointment.getAppointmentId(),
            patient.getPatientId(),
            patient.getFullName(),
            issueDate,
            action
        });
    }

    tblprescriptionlist.setModel(tableModel);

    TableColumn actionColumn =
            tblprescriptionlist.getColumnModel().getColumn(4);

    actionColumn.setCellRenderer(new ActionButtonRenderer());
    actionColumn.setCellEditor(new ActionButtonEditor());
}
    private void openPrescriptionFrame(
        int appointmentId,
        int patientId,
        String action) {

    Prescription prescription =
            prescriptionDao.findByAppointmentId(appointmentId);

    if (action.equals("Detail")) {

        if (prescription == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Prescription not found."
            );

            loadPrescriptionData();
            return;
        }

        PrescriptionFrame frame =
                new PrescriptionFrame(
                        this,
                        prescription.getPrescriptionId(),
                        appointmentId,
                        patientId,
                        doctorId,
                        true
                );

        frame.setVisible(true);
        this.setVisible(false);

    } else {

        if (prescription != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Prescription already exists."
            );

            loadPrescriptionData();
            return;
        }

        PrescriptionFrame frame =
                new PrescriptionFrame(
                        this,
                        0,
                        appointmentId,
                        patientId,
                        doctorId,
                        false
                );

        frame.setVisible(true);
        this.setVisible(false);
    }
}
    private void searchPrescription() {

    String searchText = txtsearch.getText()
            .trim()
            .toLowerCase();

    loadPrescriptionData();

    if (searchText.isEmpty()) {
        return;
    }

    for (int i = tableModel.getRowCount() - 1; i >= 0; i--) {

        String patientId = tableModel.getValueAt(i, 1).toString();
        String patientName = tableModel.getValueAt(i, 2)
                .toString().toLowerCase();

        if (!patientId.contains(searchText)
                && !patientName.contains(searchText)) {

            tableModel.removeRow(i);
        }
    }
}
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbltitle = new javax.swing.JLabel();
        lblprecriptionmanagement = new javax.swing.JLabel();
        lblsearch = new javax.swing.JLabel();
        txtsearch = new javax.swing.JTextField();
        lblprescriptionlist = new javax.swing.JLabel();
        spprescriptionlist = new javax.swing.JScrollPane();
        tblprescriptionlist = new javax.swing.JTable();
        btnrefresh = new javax.swing.JButton();
        btnback = new javax.swing.JButton();
        btnsearch = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lbltitle.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbltitle.setText("Manage Prescriptions");

        lblprecriptionmanagement.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblprecriptionmanagement.setText("Precriptions Management");

        lblsearch.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblsearch.setText("Search");

        txtsearch.addActionListener(this::txtsearchActionPerformed);

        lblprescriptionlist.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblprescriptionlist.setText("Prescription List");

        tblprescriptionlist.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblprescriptionlist.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        tblprescriptionlist.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id", "Patient Name ", "Patient Id", "Issue Date", "Action"
            }
        ));
        spprescriptionlist.setViewportView(tblprescriptionlist);

        btnrefresh.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnrefresh.setText("Refresh");
        btnrefresh.addActionListener(this::btnrefreshActionPerformed);

        btnback.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnback.setText("Back");
        btnback.addActionListener(this::btnbackActionPerformed);

        btnsearch.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnsearch.setText("Search");
        btnsearch.addActionListener(this::btnsearchActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(279, 279, 279)
                        .addComponent(lbltitle)
                        .addGap(86, 86, 86)
                        .addComponent(btnrefresh)
                        .addGap(28, 28, 28)
                        .addComponent(btnback))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(192, 192, 192)
                        .addComponent(lblsearch)
                        .addGap(18, 18, 18)
                        .addComponent(txtsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnsearch))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblprescriptionlist)
                            .addComponent(lblprecriptionmanagement))))
                .addContainerGap(43, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(spprescriptionlist, javax.swing.GroupLayout.PREFERRED_SIZE, 622, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbltitle)
                    .addComponent(btnrefresh)
                    .addComponent(btnback))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblprecriptionmanagement)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtsearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblsearch)
                    .addComponent(btnsearch))
                .addGap(18, 18, 18)
                .addComponent(lblprescriptionlist)
                .addGap(30, 30, 30)
                .addComponent(spprescriptionlist, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(54, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsearchActionPerformed
        searchPrescription();
    }//GEN-LAST:event_txtsearchActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
        dispose();

    if (parentFrame != null) {
        parentFrame.setVisible(true);
    }
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnrefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnrefreshActionPerformed
         SwingWorker<Void, Void> worker =
            new javax.swing.SwingWorker<>() {

        @Override
        protected Void doInBackground() throws Exception {
           Thread.sleep(300);
            return null;
        }

        @Override
        protected void done() {

            loadPrescriptionData();

            btnrefresh.setText("↻ Refresh");
            btnrefresh.setEnabled(true);
        }
    };

    worker.execute();
    }//GEN-LAST:event_btnrefreshActionPerformed

    private void btnsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsearchActionPerformed
        searchPrescription();
    }//GEN-LAST:event_btnsearchActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ManagePrescriptionFrame(null,1).setVisible(true));
    }
    private class ActionButtonRenderer extends JButton
        implements TableCellRenderer {

    public ActionButtonRenderer() {
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        setText(value == null ? "" : value.toString());

        return this;
    }
}
    private class ActionButtonEditor extends AbstractCellEditor
        implements TableCellEditor {

    private final JButton button = new JButton();

    private int appointmentId;
    private int patientId;
    private String action;

    public ActionButtonEditor() {

        button.addActionListener(e -> {

            fireEditingStopped();

            openPrescriptionFrame(
                    appointmentId,
                    patientId,
                    action
            );
        });
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column) {

        int modelRow = table.convertRowIndexToModel(row);

        appointmentId = Integer.parseInt(
                table.getModel().getValueAt(modelRow, 0).toString());

        patientId = Integer.parseInt(
                table.getModel().getValueAt(modelRow, 1).toString());

        action = table.getModel().getValueAt(modelRow, 4).toString();

        button.setText(action);

        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return action;
    }
}
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnrefresh;
    private javax.swing.JButton btnsearch;
    private javax.swing.JLabel lblprecriptionmanagement;
    private javax.swing.JLabel lblprescriptionlist;
    private javax.swing.JLabel lblsearch;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JScrollPane spprescriptionlist;
    private javax.swing.JTable tblprescriptionlist;
    private javax.swing.JTextField txtsearch;
    // End of variables declaration//GEN-END:variables
}
