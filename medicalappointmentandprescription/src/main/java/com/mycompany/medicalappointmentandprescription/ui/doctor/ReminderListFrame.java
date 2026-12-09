/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.medicalappointmentandprescription.ui.doctor;
import com.mycompany.medicalappointmentandprescription.dao.DoctorDao;
import com.mycompany.medicalappointmentandprescription.dao.PrescriptionDao;
import com.mycompany.medicalappointmentandprescription.dao.PatientDao;
import com.mycompany.medicalappointmentandprescription.dao.MedicineReminderDao;

import com.mycompany.medicalappointmentandprescription.models.Doctor;
import com.mycompany.medicalappointmentandprescription.models.Prescription;
import com.mycompany.medicalappointmentandprescription.models.Patient;
import com.mycompany.medicalappointmentandprescription.models.MedicineReminder;

import java.util.List;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableCellEditor;
import java.awt.Component;
import java.awt.event.ActionEvent;
/**
 *
 * @author ranbi
 */
public class ReminderListFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ReminderListFrame.class.getName());
    private final int doctorId;

    private final DoctorDao doctorDao = new DoctorDao();
    private final PrescriptionDao prescriptionDao = new PrescriptionDao();
    private final PatientDao patientDao = new PatientDao();
    private final MedicineReminderDao reminderDao = new MedicineReminderDao();

    private DefaultTableModel tableModel;
    AppointmentDashboardDoctorFrame parent;
    private final List<Integer> prescriptionIds = new ArrayList<>();
    private final List<Integer> reminderIds = new ArrayList<>();
    /**
     * Creates new form ReminderListFrame
     */
    public ReminderListFrame(AppointmentDashboardDoctorFrame parent,int doctorId) {
        initComponents();
         this.doctorId = doctorId;
         this.parent=parent;
          setLocationRelativeTo(null);

       setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

    initializeTable();
    loadDoctorDetails();
    loadReminderTable();
    }
    private void initializeTable() {

    tableModel = new DefaultTableModel(
            new Object[][]{},
            new String[]{
                "Id",
                "Patient Name",
                "Patient Id",
                "Medicine",
                "Reminder",
                "Action"
            }
    ) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 5;
        }
    };

    tblreminderlist.setModel(tableModel);

    tblreminderlist.getColumnModel()
            .getColumn(5)
            .setCellRenderer(new ActionButtonRenderer());

    tblreminderlist.getColumnModel()
            .getColumn(5)
            .setCellEditor(new ActionButtonEditor());

    tblreminderlist.setRowHeight(28);
}
    private void loadDoctorDetails() {

    Doctor doctor = doctorDao.findByDoctorId(doctorId);

    if (doctor == null) {

        lbldoctornamevalue.setText("Not Found");

        JOptionPane.showMessageDialog(
                this,
                "Doctor details not found."
        );

        return;
    }

    lbldoctornamevalue.setText(doctor.getDoctorName());
}
    private void loadReminderTable() {

    tableModel.setRowCount(0);

    prescriptionIds.clear();
    reminderIds.clear();

    List<Prescription> prescriptions =
            prescriptionDao.findByDoctorId(doctorId);

    for (Prescription prescription : prescriptions) {

        Patient patient = patientDao.findByPatientId(
                prescription.getPatientId()
        );

        if (patient == null) {
            continue;
        }

        List<MedicineReminder> reminders =
                reminderDao.findByPrescriptionId(
                        prescription.getPrescriptionId()
                );

        MedicineReminder reminder = reminders.isEmpty()
                ? null : reminders.get(0);

        String medicine = "-";
        String reminderStatus = "Not Created";
        String action = "Add";

        int reminderId = 0;

        if (reminder != null) {

            medicine = reminder.getMedicineName();
            reminderStatus = reminder.getStatus();
            action = "View";

            reminderId = reminder.getReminderId();
        }

        tableModel.addRow(new Object[]{
            prescription.getPrescriptionId(),
            patient.getFullName(),
            patient.getPatientId(),
            medicine,
            reminderStatus,
            action
        });

        prescriptionIds.add(prescription.getPrescriptionId());
        reminderIds.add(reminderId);
    }
}
   private void searchReminderTable() {

    String searchText = txtsearch.getText()
            .trim()
            .toLowerCase();

    tableModel.setRowCount(0);

    prescriptionIds.clear();
    reminderIds.clear();

    List<Prescription> prescriptions =
            prescriptionDao.findByDoctorId(doctorId);

    for (Prescription prescription : prescriptions) {

        Patient patient = patientDao.findByPatientId(
                prescription.getPatientId()
        );

        if (patient == null) {
            continue;
        }

        String patientName = patient.getFullName()
                .toLowerCase();

        String patientId = String.valueOf(
                patient.getPatientId()
        );

        if (!patientName.contains(searchText)
                && !patientId.contains(searchText)) {

            continue;
        }

        List<MedicineReminder> reminders =
                reminderDao.findByPrescriptionId(
                        prescription.getPrescriptionId()
                );

        MedicineReminder reminder = reminders.isEmpty()
                ? null : reminders.get(0);

        String medicine = "-";
        String status = "Not Created";
        String action = "Add";

        int reminderId = 0;

        if (reminder != null) {

            medicine = reminder.getMedicineName();
            status = reminder.getStatus();
            action = "View";

            reminderId = reminder.getReminderId();
        }

        tableModel.addRow(new Object[]{
            prescription.getPrescriptionId(),
            patient.getFullName(),
            patient.getPatientId(),
            medicine,
            status,
            action
        });

        prescriptionIds.add(prescription.getPrescriptionId());
        reminderIds.add(reminderId);
    }
}
   private void openAddReminder(int prescriptionId) {

    ReminderPopupDialog dialog =
            new ReminderPopupDialog(
                    this,
                    true,
                    prescriptionId,
                    doctorId
            );

    dialog.setVisible(true);

    loadReminderTable();
}
   private void openViewReminder(int reminderId) {

    ReminderPopupDialog dialog =
            new ReminderPopupDialog(
                    this,
                    true,
                    reminderId
            );

    dialog.setVisible(true);

    loadReminderTable();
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
        txtsearch = new javax.swing.JTextField();
        lblsearch = new javax.swing.JLabel();
        lbldoctorname = new javax.swing.JLabel();
        lbldoctornamevalue = new javax.swing.JLabel();
        lblreminderlist = new javax.swing.JLabel();
        spreminderlist = new javax.swing.JScrollPane();
        tblreminderlist = new javax.swing.JTable();
        btnback = new javax.swing.JButton();
        btnrefresh = new javax.swing.JButton();
        btnsearch = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lbltitle.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        lbltitle.setText("Medicine Reminder List");

        txtsearch.addActionListener(this::txtsearchActionPerformed);

        lblsearch.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblsearch.setText("Search");

        lbldoctorname.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctorname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctorname.setText("Doctor Name");

        lbldoctornamevalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctornamevalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctornamevalue.setText("-");

        lblreminderlist.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblreminderlist.setText("Reminder Lists");

        tblreminderlist.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblreminderlist.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        tblreminderlist.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Id", "Patient Name ", "Patient Id", "Medicine", "Reminder", "Action"
            }
        ));
        spreminderlist.setViewportView(tblreminderlist);

        btnback.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnback.setText("Back");
        btnback.addActionListener(this::btnbackActionPerformed);

        btnrefresh.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnrefresh.setText("Refresh");
        btnrefresh.addActionListener(this::btnrefreshActionPerformed);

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
                        .addGap(212, 212, 212)
                        .addComponent(lblsearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnsearch))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblreminderlist)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbldoctorname)
                                .addGap(50, 50, 50)
                                .addComponent(lbldoctornamevalue)))))
                .addContainerGap(227, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(spreminderlist, javax.swing.GroupLayout.PREFERRED_SIZE, 647, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
            .addGroup(layout.createSequentialGroup()
                .addGap(259, 259, 259)
                .addComponent(lbltitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnrefresh)
                .addGap(18, 18, 18)
                .addComponent(btnback)
                .addGap(56, 56, 56))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbltitle)
                    .addComponent(btnrefresh)
                    .addComponent(btnback))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbldoctorname, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbldoctornamevalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtsearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblsearch)
                    .addComponent(btnsearch))
                .addGap(20, 20, 20)
                .addComponent(lblreminderlist)
                .addGap(27, 27, 27)
                .addComponent(spreminderlist, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(80, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsearchActionPerformed
       searchReminderTable();
    }//GEN-LAST:event_txtsearchActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
            if (parent != null)
           parent.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnrefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnrefreshActionPerformed
        searchReminderTable();
    }//GEN-LAST:event_btnrefreshActionPerformed

    private void btnsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsearchActionPerformed
         btnrefresh.setEnabled(false);
    btnrefresh.setText("Refreshing...");

    javax.swing.SwingWorker<Void, Void> worker =
            new javax.swing.SwingWorker<>() {

        @Override
        protected Void doInBackground() {
            return null;
        }

        @Override
        protected void done() {

            txtsearch.setText("");

            loadDoctorDetails();
            loadReminderTable();

            btnrefresh.setEnabled(true);
            btnrefresh.setText("Refresh");
        }
    };

    worker.execute();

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
        java.awt.EventQueue.invokeLater(() -> new ReminderListFrame(null,1).setVisible(true));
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

    private int selectedRow;

    public ActionButtonEditor() {

        button.addActionListener((ActionEvent e) -> {

            int modelRow = tblreminderlist.convertRowIndexToModel(
                    selectedRow
            );

            int prescriptionId = prescriptionIds.get(modelRow);
            int reminderId = reminderIds.get(modelRow);

            fireEditingStopped();

            if (reminderId == 0) {

                openAddReminder(prescriptionId);

            } else {

                openViewReminder(reminderId);
            }
        });
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column) {

        selectedRow = row;

        button.setText(value == null ? "" : value.toString());

        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return button.getText();
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnrefresh;
    private javax.swing.JButton btnsearch;
    private javax.swing.JLabel lbldoctorname;
    private javax.swing.JLabel lbldoctornamevalue;
    private javax.swing.JLabel lblreminderlist;
    private javax.swing.JLabel lblsearch;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JScrollPane spreminderlist;
    private javax.swing.JTable tblreminderlist;
    private javax.swing.JTextField txtsearch;
    // End of variables declaration//GEN-END:variables
}
