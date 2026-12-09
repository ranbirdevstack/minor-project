/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.medicalappointmentandprescription.ui.doctor;
import com.mycompany.medicalappointmentandprescription.dao.AppointmentDao;
import com.mycompany.medicalappointmentandprescription.dao.PatientDao;
import com.mycompany.medicalappointmentandprescription.dao.DoctorDao;
import com.mycompany.medicalappointmentandprescription.dao.PrescriptionDao;

import com.mycompany.medicalappointmentandprescription.models.Appointment;
import com.mycompany.medicalappointmentandprescription.models.Patient;
import com.mycompany.medicalappointmentandprescription.models.Doctor;
import com.mycompany.medicalappointmentandprescription.models.Prescription;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;
/**
 *
 * @author ranbi
 */
public class PrescriptionFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PrescriptionFrame.class.getName());
    ManagePrescriptionFrame parentFrame;

    private final int prescriptionId;
    private final int appointmentId;
    private final int patientId;
    private final int doctorId;

    private final boolean existingMode;

    private final PrescriptionDao prescriptionDao = new PrescriptionDao();
    private final AppointmentDao appointmentDao = new AppointmentDao();
    private final PatientDao patientDao = new PatientDao();
    private final DoctorDao doctorDao = new DoctorDao();

   private final DateTimeFormatter dateFormatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");

private Prescription currentPrescription;
    /**
     * Creates new form PrescriptionFrame
     */
    public PrescriptionFrame( ManagePrescriptionFrame parent, int prescriptionId,int appointmentId,int patientId, int doctorId,boolean existingMode) {
        initComponents();
         this.parentFrame = parent;
        this.prescriptionId = prescriptionId;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
       this.existingMode = existingMode;

    if (existingMode) {
        lbltitle.setText("Prescription Details");
    } else {
        lbltitle.setText("Create Prescription");
    }
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    setLocationRelativeTo(parent);
    loadPatientDetails();
loadDoctorDetails();
loadAppointmentDetails();

if (existingMode) {
    loadPrescriptionDetails();
       btnsave.setVisible(false);
}
 else {
    btnupdate.setVisible(false);
    btndelete.setVisible(false);

}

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

    lblpatientnamevalue.setText(patient.getFullName());
    lblagevalue.setText(String.valueOf(patient.getAge()));
    lblgendervalue.setText(patient.getGender());
    lblcontactvalue.setText(patient.getContactNumber());
}
    private void loadDoctorDetails() {

    Doctor doctor = doctorDao.findByDoctorId(doctorId);

    if (doctor == null) {
        JOptionPane.showMessageDialog(
                this,
                "Doctor details not found."
        );
        return;
    }

    lbldoctornamevalue.setText(doctor.getDoctorName());
    lblspecializationvalue.setText(doctor.getSpecialization());
    lbldoccontactvalue.setText(doctor.getContactNumber());
}
    private void loadAppointmentDetails() {

    Appointment appointment =
            appointmentDao.findByAppointmentId(appointmentId);

    if (appointment == null) {
        JOptionPane.showMessageDialog(
                this,
                "Appointment details not found."
        );
        return;
    }

    lblappointmentidvalue.setText(
            String.valueOf(appointment.getAppointmentId())
    );

    lblissuedatevalue.setText(
            LocalDate.now().format(dateFormatter)
    );
}
    private void loadPrescriptionDetails() {

    currentPrescription =
            prescriptionDao.findByPrescriptionId(prescriptionId);

    if (currentPrescription == null) {

        JOptionPane.showMessageDialog(
                this,
                "Prescription details not found."
        );

        return;
    }
    lblprescriptionidvalue.setText(
            String.valueOf(currentPrescription.getPrescriptionId())
    );
    lblappointmentidvalue.setText(
            String.valueOf(currentPrescription.getAppointmentId())
    );
    lblissuedatevalue.setText(
            currentPrescription.getIssueDate().format(dateFormatter)
    );
    txtareamedicineanddosage.setText(
            currentPrescription.getMedicineAndDosage()
    );
    txtareaclinicalnotes.setText(
            currentPrescription.getClinicalNotes()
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
        lblpatientinfomation = new javax.swing.JLabel();
        lblpatientname = new javax.swing.JLabel();
        lblpatientnamevalue = new javax.swing.JLabel();
        lblage = new javax.swing.JLabel();
        lblagevalue = new javax.swing.JLabel();
        lblgender = new javax.swing.JLabel();
        lblgendervalue = new javax.swing.JLabel();
        lblcontact = new javax.swing.JLabel();
        lblcontactvalue = new javax.swing.JLabel();
        lbldoctorinfomation = new javax.swing.JLabel();
        lbldoctorname = new javax.swing.JLabel();
        lbldoctornamevalue = new javax.swing.JLabel();
        lblspecialization = new javax.swing.JLabel();
        lblspecializationvalue = new javax.swing.JLabel();
        lbldoccontact = new javax.swing.JLabel();
        lbldoccontactvalue = new javax.swing.JLabel();
        lblprescriptioninfomation = new javax.swing.JLabel();
        lblappointmentid = new javax.swing.JLabel();
        lblappointmentidvalue = new javax.swing.JLabel();
        lblpresrciptionid = new javax.swing.JLabel();
        lblprescriptionidvalue = new javax.swing.JLabel();
        lblissuedate = new javax.swing.JLabel();
        lblissuedatevalue = new javax.swing.JLabel();
        lblmedicineanddosage = new javax.swing.JLabel();
        spmedicineanddosage = new javax.swing.JScrollPane();
        txtareamedicineanddosage = new javax.swing.JTextArea();
        lblclinicalnotes = new javax.swing.JLabel();
        spclinicalnotes = new javax.swing.JScrollPane();
        txtareaclinicalnotes = new javax.swing.JTextArea();
        btnback = new javax.swing.JButton();
        btnviewmedicalhistory = new javax.swing.JButton();
        btnupdate = new javax.swing.JButton();
        btnsave = new javax.swing.JButton();
        btndelete = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lbltitle.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbltitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltitle.setText("Title");

        lblpatientinfomation.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientinfomation.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientinfomation.setText("Patient Information");

        lblpatientname.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientname.setText("Patient Name");

        lblpatientnamevalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientnamevalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientnamevalue.setText("Patient Name");

        lblage.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblage.setText("Age");

        lblagevalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblagevalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblagevalue.setText("Age");

        lblgender.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblgender.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblgender.setText("Gender");

        lblgendervalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblgendervalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblgendervalue.setText("Gender");

        lblcontact.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblcontact.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblcontact.setText("Contact Number");

        lblcontactvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblcontactvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblcontactvalue.setText("Contact Number");

        lbldoctorinfomation.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctorinfomation.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctorinfomation.setText("Doctor Information");

        lbldoctorname.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctorname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctorname.setText("Doctor Name");

        lbldoctornamevalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctornamevalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctornamevalue.setText("Doctor Name");

        lblspecialization.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblspecialization.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblspecialization.setText("Specialization");

        lblspecializationvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblspecializationvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblspecializationvalue.setText("Specialization");

        lbldoccontact.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoccontact.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoccontact.setText("Contact Number");

        lbldoccontactvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoccontactvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoccontactvalue.setText("Contact Number");

        lblprescriptioninfomation.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblprescriptioninfomation.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblprescriptioninfomation.setText("Prescription Information");

        lblappointmentid.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblappointmentid.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblappointmentid.setText("Appointment Id");

        lblappointmentidvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblappointmentidvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblappointmentidvalue.setText("-");

        lblpresrciptionid.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpresrciptionid.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpresrciptionid.setText("Prescription Id");

        lblprescriptionidvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblprescriptionidvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblprescriptionidvalue.setText("-");

        lblissuedate.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblissuedate.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblissuedate.setText("Issue Date");

        lblissuedatevalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblissuedatevalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblissuedatevalue.setText("-");

        lblmedicineanddosage.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblmedicineanddosage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblmedicineanddosage.setText("Medicine and Dosage");

        txtareamedicineanddosage.setColumns(20);
        txtareamedicineanddosage.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtareamedicineanddosage.setRows(5);
        spmedicineanddosage.setViewportView(txtareamedicineanddosage);

        lblclinicalnotes.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblclinicalnotes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblclinicalnotes.setText("Clincal Notes");

        txtareaclinicalnotes.setColumns(20);
        txtareaclinicalnotes.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtareaclinicalnotes.setRows(5);
        spclinicalnotes.setViewportView(txtareaclinicalnotes);

        btnback.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnback.setText("Back");
        btnback.addActionListener(this::btnbackActionPerformed);

        btnviewmedicalhistory.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnviewmedicalhistory.setText("View Medical History");
        btnviewmedicalhistory.addActionListener(this::btnviewmedicalhistoryActionPerformed);

        btnupdate.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnupdate.setText("Update");
        btnupdate.addActionListener(this::btnupdateActionPerformed);

        btnsave.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnsave.setText("Save");
        btnsave.addActionListener(this::btnsaveActionPerformed);

        btndelete.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btndelete.setText("Delete");
        btndelete.addActionListener(this::btndeleteActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnviewmedicalhistory)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lbldoctorinfomation)
                                .addComponent(lblpatientinfomation))
                            .addGap(293, 293, 293))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(lbltitle)
                            .addGap(335, 335, 335))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(lblprescriptioninfomation)
                            .addGap(283, 283, 283)))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblpatientname)
                                    .addComponent(lblgender))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblgendervalue)
                                    .addComponent(lblpatientnamevalue)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbldoctorname)
                                            .addComponent(lbldoccontact))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addComponent(lbldoccontactvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(27, 27, 27)
                                                .addComponent(lbldoctornamevalue))))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblappointmentid)
                                            .addComponent(lblissuedate))
                                        .addGap(33, 33, 33)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblissuedatevalue)
                                            .addComponent(lblappointmentidvalue))))
                                .addGap(187, 187, 187)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblspecialization)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(lblspecializationvalue))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(btndelete)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(lblpresrciptionid)
                                            .addGap(33, 33, 33)
                                            .addComponent(lblprescriptionidvalue)))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblmedicineanddosage)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(spmedicineanddosage, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(51, 51, 51)
                                .addComponent(lblclinicalnotes)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(spclinicalnotes, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(383, 383, 383)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnback)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblage)
                                            .addComponent(lblcontact))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblagevalue)
                                            .addComponent(lblcontactvalue)))))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(158, 158, 158)
                        .addComponent(btnupdate)
                        .addGap(101, 101, 101)
                        .addComponent(btnsave)))
                .addContainerGap(85, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbltitle)
                    .addComponent(btnback))
                .addGap(18, 18, 18)
                .addComponent(lblpatientinfomation)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblpatientname)
                    .addComponent(lblpatientnamevalue)
                    .addComponent(lblage)
                    .addComponent(lblagevalue))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblgender)
                    .addComponent(lblgendervalue)
                    .addComponent(lblcontact)
                    .addComponent(lblcontactvalue))
                .addGap(28, 28, 28)
                .addComponent(lbldoctorinfomation)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbldoctorname)
                        .addComponent(lbldoctornamevalue))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblspecialization)
                        .addComponent(lblspecializationvalue)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbldoccontactvalue, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbldoccontact))
                .addGap(56, 56, 56)
                .addComponent(lblprescriptioninfomation)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblappointmentid, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblappointmentidvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblpresrciptionid, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblprescriptionidvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblissuedatevalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblissuedate, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblmedicineanddosage)
                    .addComponent(spmedicineanddosage, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblclinicalnotes)
                    .addComponent(spclinicalnotes, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnviewmedicalhistory)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnupdate)
                    .addComponent(btnsave)
                    .addComponent(btndelete))
                .addGap(86, 86, 86))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
          dispose();

    if (parentFrame != null) {
        parentFrame.setVisible(true);
    }
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnviewmedicalhistoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnviewmedicalhistoryActionPerformed
        MedicalHistoryFrame frame = new MedicalHistoryFrame(
            this,
            patientId,
            doctorId,
            MedicalHistoryFrame.ViewMode.ALL_DOCTORS_VIEW
    );

    frame.setVisible(true);
    }//GEN-LAST:event_btnviewmedicalhistoryActionPerformed

    private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnupdateActionPerformed
           if (currentPrescription == null) {
        JOptionPane.showMessageDialog(this,
                "Prescription details not found.");
        return;
    }

    String medicine = txtareamedicineanddosage.getText().trim();
    String clinicalNotes = txtareaclinicalnotes.getText().trim();

    if (medicine.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Please enter Medicine and Dosage.");
        return;
    }

    if (clinicalNotes.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Please enter Clinical Notes.");
        return;
    }

    int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to update this prescription?",
            "Confirm Update",
            JOptionPane.YES_NO_OPTION
    );

    if (choice != JOptionPane.YES_OPTION) {
        return;
    }

    Prescription prescription = new Prescription(
            currentPrescription.getPrescriptionId(),
            appointmentId,
            patientId,
            doctorId,
            currentPrescription.getIssueDate(),
            medicine,
            clinicalNotes
    );

    boolean updated = prescriptionDao.updatePrescription(prescription);

    if (updated) {

        currentPrescription = prescription;

        JOptionPane.showMessageDialog(this,
                "Prescription updated successfully.");

    } else {

        JOptionPane.showMessageDialog(this,
                "Unable to update prescription.");
    }
    }//GEN-LAST:event_btnupdateActionPerformed

    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveActionPerformed
        String medicine = txtareamedicineanddosage.getText().trim();
    String clinicalNotes = txtareaclinicalnotes.getText().trim();

    if (medicine.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Please enter Medicine and Dosage.");
        txtareamedicineanddosage.requestFocus();
        return;
    }

    if (clinicalNotes.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Please enter Clinical Notes.");
        txtareaclinicalnotes.requestFocus();
        return;
    }

    Prescription prescription = new Prescription(
            0,
            appointmentId,
            patientId,
            doctorId,
            LocalDate.now(),
            medicine,
            clinicalNotes
    );

    boolean saved = prescriptionDao.addPrescription(prescription);

    if (saved) {

        currentPrescription = prescription;

        lblprescriptionidvalue.setText(
                String.valueOf(prescription.getPrescriptionId())
        );

        lblissuedatevalue.setText(
                prescription.getIssueDate().format(dateFormatter)
        );

        btnsave.setVisible(false);
        btnupdate.setVisible(true);
        btndelete.setVisible(true);

        JOptionPane.showMessageDialog(this,
                "Prescription saved successfully.");

    } else {

        JOptionPane.showMessageDialog(this,
                "Unable to save prescription. "
                + "A prescription may already exist for this appointment.");
    }
    }//GEN-LAST:event_btnsaveActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
         if (currentPrescription == null) {
        JOptionPane.showMessageDialog(this,
                "Prescription details not found.");
        return;
    }

    int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this prescription?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (choice != JOptionPane.YES_OPTION) {
        return;
    }

    boolean deleted = prescriptionDao.deletePrescription(
            currentPrescription.getPrescriptionId()
    );

    if (deleted) {

        JOptionPane.showMessageDialog(this,
                "Prescription deleted successfully.");

        dispose();

        if (parentFrame != null) {
            parentFrame.setVisible(true);
        }

    } else {

        JOptionPane.showMessageDialog(this,
                "Prescription cannot be deleted. "
                + "It may have linked medicine reminders.");
    }
    }//GEN-LAST:event_btndeleteActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new PrescriptionFrame(null,1,1,1,1,false).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnsave;
    private javax.swing.JButton btnupdate;
    private javax.swing.JButton btnviewmedicalhistory;
    private javax.swing.JLabel lblage;
    private javax.swing.JLabel lblagevalue;
    private javax.swing.JLabel lblappointmentid;
    private javax.swing.JLabel lblappointmentidvalue;
    private javax.swing.JLabel lblclinicalnotes;
    private javax.swing.JLabel lblcontact;
    private javax.swing.JLabel lblcontactvalue;
    private javax.swing.JLabel lbldoccontact;
    private javax.swing.JLabel lbldoccontactvalue;
    private javax.swing.JLabel lbldoctorinfomation;
    private javax.swing.JLabel lbldoctorname;
    private javax.swing.JLabel lbldoctornamevalue;
    private javax.swing.JLabel lblgender;
    private javax.swing.JLabel lblgendervalue;
    private javax.swing.JLabel lblissuedate;
    private javax.swing.JLabel lblissuedatevalue;
    private javax.swing.JLabel lblmedicineanddosage;
    private javax.swing.JLabel lblpatientinfomation;
    private javax.swing.JLabel lblpatientname;
    private javax.swing.JLabel lblpatientnamevalue;
    private javax.swing.JLabel lblprescriptionidvalue;
    private javax.swing.JLabel lblprescriptioninfomation;
    private javax.swing.JLabel lblpresrciptionid;
    private javax.swing.JLabel lblspecialization;
    private javax.swing.JLabel lblspecializationvalue;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JScrollPane spclinicalnotes;
    private javax.swing.JScrollPane spmedicineanddosage;
    private javax.swing.JTextArea txtareaclinicalnotes;
    private javax.swing.JTextArea txtareamedicineanddosage;
    // End of variables declaration//GEN-END:variables
}
