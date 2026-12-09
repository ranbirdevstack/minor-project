/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.medicalappointmentandprescription.ui.doctor;
import com.mycompany.medicalappointmentandprescription.dao.PrescriptionDao;
import com.mycompany.medicalappointmentandprescription.dao.PatientDao;
import com.mycompany.medicalappointmentandprescription.dao.DoctorDao;

import com.mycompany.medicalappointmentandprescription.models.Prescription;
import com.mycompany.medicalappointmentandprescription.models.Patient;
import com.mycompany.medicalappointmentandprescription.models.Doctor;

import com.mycompany.medicalappointmentandprescription.utils.PDFExportUtil;

import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableCellEditor;

import java.awt.Component;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author ranbi
 */
public class ReportDoctorFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ReportDoctorFrame.class.getName());
    private final int doctorId;
     AppointmentDashboardDoctorFrame parent;
    private final PrescriptionDao prescriptionDao = new PrescriptionDao();
    private final PatientDao patientDao = new PatientDao();
    private final DoctorDao doctorDao = new DoctorDao();

   private Doctor currentDoctor;

   private List<Prescription> displayedPrescriptions = new ArrayList<>();

   private final DateTimeFormatter dateFormatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");
    /**
     * Creates new form ReportDoctorFrame
     */
    public ReportDoctorFrame(AppointmentDashboardDoctorFrame parent,int doctorId) {
        initComponents();
        this.doctorId = doctorId;
        this.parent=parent;
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
      setLocationRelativeTo(null);

    loadDoctorDetails();
    loadPrescriptionReport();
    }
     private void loadDoctorDetails() {

    currentDoctor = doctorDao.findByDoctorId(doctorId);

    if (currentDoctor == null) {

        JOptionPane.showMessageDialog(
                this,
                "Doctor details not found."
        );

        return;
    }
}
     private void loadPrescriptionReport() {

    DefaultTableModel model = new DefaultTableModel(
            new String[]{
                "Prescription ID",
                "Patient Name",
                "Date",
                "Action"
            }, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 3;
        }
    };

    displayedPrescriptions.clear();

    List<Prescription> prescriptions =
            prescriptionDao.findByDoctorId(doctorId);

    if (prescriptions != null) {

        for (Prescription prescription : prescriptions) {

            if (prescription.getDoctorId() != doctorId) {
                continue;
            }

            Patient patient = patientDao.findByPatientId(
                    prescription.getPatientId()
            );

            if (patient == null) {
                continue;
            }

            displayedPrescriptions.add(prescription);

            model.addRow(new Object[]{
                prescription.getPrescriptionId(),
                patient.getFullName(),
                prescription.getIssueDate() == null
                        ? "-"
                        : prescription.getIssueDate().format(dateFormatter),
                "Export PDF"
            });
        }
    }

    tblreport.setModel(model);

    tblreport.getColumnModel()
            .getColumn(3)
            .setCellRenderer(new ExportButtonRenderer());

    tblreport.getColumnModel()
            .getColumn(3)
            .setCellEditor(new ExportButtonEditor());
}
     private void exportPrescription(int prescriptionId) {

    Prescription prescription =
            prescriptionDao.findByPrescriptionId(prescriptionId);

    if (prescription == null) {

        JOptionPane.showMessageDialog(
                this,
                "Prescription not found."
        );

        return;
    }

    // Ensure prescription belongs to logged-in doctor
    if (prescription.getDoctorId() != doctorId) {

        JOptionPane.showMessageDialog(
                this,
                "You are not authorized to export this prescription."
        );

        return;
    }

    Patient patient = patientDao.findByPatientId(
            prescription.getPatientId()
    );

    if (patient == null || currentDoctor == null) {

        JOptionPane.showMessageDialog(
                this,
                "Patient or doctor details not found."
        );

        return;
    }

    PDFExportUtil.exportStaffPrescriptionPDF(
            prescription,
            patient,
            currentDoctor
    );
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
        lblreportmangement = new javax.swing.JLabel();
        spreport = new javax.swing.JScrollPane();
        tblreport = new javax.swing.JTable();
        btnrefresh = new javax.swing.JButton();
        btnback = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lbltitle.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbltitle.setText("Report Generation");

        lblreportmangement.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblreportmangement.setText("Report Management");

        tblreport.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblreport.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        tblreport.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Prescription ID", "Patient Name", "Date", "Action"
            }
        ));
        spreport.setViewportView(tblreport);

        btnrefresh.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnrefresh.setText("Refresh");
        btnrefresh.addActionListener(this::btnrefreshActionPerformed);

        btnback.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnback.setText("Back");
        btnback.addActionListener(this::btnbackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(lblreportmangement)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(274, 274, 274)
                        .addComponent(lbltitle)
                        .addGap(95, 95, 95)
                        .addComponent(btnrefresh)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                        .addComponent(btnback))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(spreport, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(32, 32, 32))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbltitle)
                    .addComponent(btnrefresh)
                    .addComponent(btnback))
                .addGap(41, 41, 41)
                .addComponent(lblreportmangement)
                .addGap(30, 30, 30)
                .addComponent(spreport, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(72, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnrefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnrefreshActionPerformed
           btnrefresh.setEnabled(false);
    btnrefresh.setText("Refreshing...");

    SwingWorker<Void, Void> worker = new SwingWorker<>() {

        @Override
        protected Void doInBackground() throws Exception {

            Thread.sleep(300);
            return null;
        }

        @Override
        protected void done() {

            loadPrescriptionReport();

            btnrefresh.setEnabled(true);
            btnrefresh.setText("Refresh");
        }
    };

    worker.execute();

    }//GEN-LAST:event_btnrefreshActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
          if (parent != null)
           parent.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnbackActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ReportDoctorFrame(null,1).setVisible(true));
    }
private class ExportButtonRenderer extends JButton
        implements TableCellRenderer {

    public ExportButtonRenderer() {
        setText("Export PDF");
    }
   
    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        setText("Export PDF");

        return this;
    }
} 
private class ExportButtonEditor extends AbstractCellEditor
        implements TableCellEditor {

    private final JButton button = new JButton("Export PDF");

    private int selectedPrescriptionId;

    public ExportButtonEditor() {

        button.addActionListener(e -> {

            fireEditingStopped();

            exportPrescription(selectedPrescriptionId);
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

        selectedPrescriptionId = Integer.parseInt(
                table.getModel()
                        .getValueAt(modelRow, 0).toString()
        );

        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return "Export PDF";
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnrefresh;
    private javax.swing.JLabel lblreportmangement;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JScrollPane spreport;
    private javax.swing.JTable tblreport;
    // End of variables declaration//GEN-END:variables
}
