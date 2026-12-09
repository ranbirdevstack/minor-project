/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.medicalappointmentandprescription.ui.doctor;
import java.awt.Frame;
import com.mycompany.medicalappointmentandprescription.dao.MedicalHistoryDao;
import com.mycompany.medicalappointmentandprescription.dao.PatientDao;
import com.mycompany.medicalappointmentandprescription.dao.DoctorDao;

import com.mycompany.medicalappointmentandprescription.models.MedicalHistory;
import com.mycompany.medicalappointmentandprescription.models.Patient;
import com.mycompany.medicalappointmentandprescription.models.Doctor;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ranbi
 */
public class MedicalHistoryFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MedicalHistoryFrame.class.getName());
    public enum ViewMode {
    ALL_DOCTORS_VIEW,
    DOCTOR_VIEW
}
private final Frame parentFrame;
private final int patientId;
private final int doctorId;
private final ViewMode viewMode;

private final MedicalHistoryDao medicalHistoryDao =new MedicalHistoryDao();

   private final PatientDao patientDao =new PatientDao();

   private final DoctorDao doctorDao =  new DoctorDao();

      private DefaultTableModel tableModel;

    private final List<MedicalHistory> displayedHistory = new ArrayList<>();

   private final DateTimeFormatter dateFormatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");
    /**
     * Creates new form MedicalHistoryFrame
     */
    public MedicalHistoryFrame(Frame parent,int patientId,int doctorId,ViewMode viewMode) {
        initComponents();
         this.parentFrame = parent;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.viewMode = viewMode;
        
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    setLocationRelativeTo(parent);

    txtareatreatmentnotes.setEditable(false);

    if (viewMode == ViewMode.DOCTOR_VIEW) {

       

        lbltitle.setText("Clinical History");

        lbltableheading.setText("Clinical History Records");

        btnaddhistory.setVisible(true);

    } else {

     

        lbltitle.setText("Medical History");

        lbltableheading.setText("Medical History Records");

        btnaddhistory.setVisible(false);
    }

    loadPatientDetails();
    loadMedicalHistory();

    tblrecords.getSelectionModel().addListSelectionListener(e -> {

        if (!e.getValueIsAdjusting()) {
            showSelectedTreatmentNotes();
        }

    });
    }
private void loadPatientDetails() {

    Patient patient = patientDao.findByPatientId(patientId);

    if (patient == null) {

        JOptionPane.showMessageDialog(
                this,
                "Patient details not found."
        );

        return;
    }

    lblpatientidvalue.setText(
            String.valueOf(patient.getPatientId())
    );

    lblpatientnamevalue.setText(
            patient.getFullName()
    );
}
private void createTableModel() {

    String[] columns;

    if (viewMode == ViewMode.DOCTOR_VIEW) {

        columns = new String[]{
            "History ID",
            "Recorded Date",
            "Symptoms",
            "Diagnosis"
        };

    } else {

        columns = new String[]{
            "History ID",
            "Recorded Date",
            "Doctor Name",
            "Symptoms",
            "Diagnosis"
        };
    }

    tableModel = new DefaultTableModel(columns, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblrecords.setModel(tableModel);
}
private void loadMedicalHistory() {

    createTableModel();

    displayedHistory.clear();

    txtareatreatmentnotes.setText("");

    List<MedicalHistory> historyList =
            medicalHistoryDao.findByPatientId(patientId);

    if (historyList == null) {
        return;
    }

    for (MedicalHistory history : historyList) {

        if (viewMode == ViewMode.DOCTOR_VIEW
                && history.getDoctorId() != doctorId) {

            continue;
        }

        displayedHistory.add(history);

        String recordedDate = history.getRecordedAt()
                .toLocalDate()
                .format(dateFormatter);

        if (viewMode == ViewMode.DOCTOR_VIEW) {

            tableModel.addRow(new Object[]{
                history.getHistoryId(),
                recordedDate,
                history.getSymptoms(),
                history.getDiagnosis()
            });

        } else {

            Doctor doctor = doctorDao.findByDoctorId(
                    history.getDoctorId()
            );

            String doctorName = doctor != null
                    ? doctor.getDoctorName()
                    : "Unknown";

            tableModel.addRow(new Object[]{
                history.getHistoryId(),
                recordedDate,
                doctorName,
                history.getSymptoms(),
                history.getDiagnosis()
            });
        }
    }
}
private void showSelectedTreatmentNotes() {

    int selectedRow = tblrecords.getSelectedRow();

    if (selectedRow == -1) {
        txtareatreatmentnotes.setText("");
        return;
    }

    int modelRow = tblrecords.convertRowIndexToModel(selectedRow);

    if (modelRow < 0 || modelRow >= displayedHistory.size()) {
        return;
    }

    MedicalHistory history = displayedHistory.get(modelRow);

    txtareatreatmentnotes.setText(
            history.getTreatmentNotes()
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
        lblpatientinformation = new javax.swing.JLabel();
        lblpatientid = new javax.swing.JLabel();
        lblpatientidvalue = new javax.swing.JLabel();
        lblpatientname = new javax.swing.JLabel();
        lblpatientnamevalue = new javax.swing.JLabel();
        lbltableheading = new javax.swing.JLabel();
        sprecords = new javax.swing.JScrollPane();
        tblrecords = new javax.swing.JTable();
        sptreatmentnotes = new javax.swing.JScrollPane();
        txtareatreatmentnotes = new javax.swing.JTextArea();
        btnrefresh = new javax.swing.JButton();
        btnback = new javax.swing.JButton();
        btnaddhistory = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        lbltitle.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbltitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltitle.setText("Title");

        lblpatientinformation.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientinformation.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientinformation.setText("Patient Information");

        lblpatientid.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientid.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientid.setText("Patient Id");

        lblpatientidvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientidvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientidvalue.setText("Patient Id");

        lblpatientname.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientname.setText("Patient Name");

        lblpatientnamevalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientnamevalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientnamevalue.setText("Patient Name");

        lbltableheading.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbltableheading.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltableheading.setText("Table heading");

        tblrecords.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblrecords.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        tblrecords.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "History Id", "Recorded Date", "Doctor Name", "Symptoms", "Diagnosis"
            }
        ));
        sprecords.setViewportView(tblrecords);

        txtareatreatmentnotes.setColumns(20);
        txtareatreatmentnotes.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtareatreatmentnotes.setRows(5);
        sptreatmentnotes.setViewportView(txtareatreatmentnotes);

        btnrefresh.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnrefresh.setText("Refresh");
        btnrefresh.addActionListener(this::btnrefreshActionPerformed);

        btnback.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnback.setText("Back");
        btnback.addActionListener(this::btnbackActionPerformed);

        btnaddhistory.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnaddhistory.setText("Add History");
        btnaddhistory.addActionListener(this::btnaddhistoryActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(319, 319, 319)
                .addComponent(lbltitle)
                .addGap(121, 121, 121)
                .addComponent(btnrefresh)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)
                .addComponent(btnback)
                .addGap(52, 52, 52))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnaddhistory)
                .addGap(113, 113, 113))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(sptreatmentnotes, javax.swing.GroupLayout.PREFERRED_SIZE, 578, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(22, 22, 22)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(99, 99, 99)
                                    .addComponent(lblpatientidvalue)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblpatientnamevalue))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblpatientid)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblpatientname)
                                    .addGap(117, 117, 117))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lbltableheading)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(274, 274, 274)
                                            .addComponent(lblpatientinformation)))
                                    .addGap(205, 205, 205))))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(65, 65, 65)
                            .addComponent(sprecords, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbltitle)
                    .addComponent(btnrefresh)
                    .addComponent(btnback))
                .addGap(18, 18, 18)
                .addComponent(lblpatientinformation, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblpatientid, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblpatientidvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblpatientname, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblpatientnamevalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addComponent(lbltableheading, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(sprecords, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(sptreatmentnotes, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62)
                .addComponent(btnaddhistory)
                .addContainerGap(73, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

            loadPatientDetails();
        loadMedicalHistory();

            btnrefresh.setText("↻ Refresh");
            btnrefresh.setEnabled(true);
        }
    };

    worker.execute();
    }//GEN-LAST:event_btnrefreshActionPerformed

    private void btnaddhistoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddhistoryActionPerformed
       if (viewMode != ViewMode.DOCTOR_VIEW) {
        return;
    }

    AddMedicalHistoryFrame frame = new AddMedicalHistoryFrame(
            this,
            patientId,
            doctorId
    );

    frame.setVisible(true);
    }//GEN-LAST:event_btnaddhistoryActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new MedicalHistoryFrame( null, 1,1,ViewMode.ALL_DOCTORS_VIEW).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnaddhistory;
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnrefresh;
    private javax.swing.JLabel lblpatientid;
    private javax.swing.JLabel lblpatientidvalue;
    private javax.swing.JLabel lblpatientinformation;
    private javax.swing.JLabel lblpatientname;
    private javax.swing.JLabel lblpatientnamevalue;
    private javax.swing.JLabel lbltableheading;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JScrollPane sprecords;
    private javax.swing.JScrollPane sptreatmentnotes;
    private javax.swing.JTable tblrecords;
    private javax.swing.JTextArea txtareatreatmentnotes;
    // End of variables declaration//GEN-END:variables
}
