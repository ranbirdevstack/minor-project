/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.medicalappointmentandprescription.ui.doctor;
import com.mycompany.medicalappointmentandprescription.dao.DoctorDao;
import com.mycompany.medicalappointmentandprescription.dao.PatientDao;
import com.mycompany.medicalappointmentandprescription.dao.PrescriptionDao;
import com.mycompany.medicalappointmentandprescription.dao.MedicineReminderDao;
import com.mycompany.medicalappointmentandprescription.dao.MedicineReminderNotificationDao;
import com.mycompany.medicalappointmentandprescription.dao.MedicineDoseHistoryDao;

import com.mycompany.medicalappointmentandprescription.models.Doctor;
import com.mycompany.medicalappointmentandprescription.models.Patient;
import com.mycompany.medicalappointmentandprescription.models.Prescription;
import com.mycompany.medicalappointmentandprescription.models.MedicineReminder;
import com.mycompany.medicalappointmentandprescription.models.MedicineReminderNotification;
import com.mycompany.medicalappointmentandprescription.models.MedicineDoseHistory;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author ranbi
 */
public class ReminderPopupDialog extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ReminderPopupDialog.class.getName());
    private final DoctorDao doctorDao = new DoctorDao();
    private final PatientDao patientDao = new PatientDao();
    private final PrescriptionDao prescriptionDao = new PrescriptionDao();

   private final MedicineReminderDao reminderDao = new MedicineReminderDao();
   private final MedicineReminderNotificationDao notificationDao =  new MedicineReminderNotificationDao();

   private final MedicineDoseHistoryDao historyDao = new MedicineDoseHistoryDao(reminderDao);

   private int prescriptionId;
   private int doctorId;
   private int reminderId;

   private boolean addMode;

   private static final DateTimeFormatter DATE_FORMAT =DateTimeFormatter.ofPattern("dd-MM-yyyy");

   private static final DateTimeFormatter TIME_FORMAT =DateTimeFormatter.ofPattern("HH:mm");
    /**
     * Creates new form ReminderPopupDialog
     */
    public ReminderPopupDialog(java.awt.Frame parent, boolean modal,int prescriptionId,int doctorId) {
        super(parent, modal);
        initComponents();
         this.prescriptionId = prescriptionId;
    this.doctorId = doctorId;
    this.addMode = true;
     lbltitle.setText("Add Medicine Reminder");
    configureAddMode();
    loadPrescriptionDetails();
   

    setLocationRelativeTo(parent);
    }
    public ReminderPopupDialog(java.awt.Frame parent, boolean modal,int reminderId) {

    super(parent, modal);
    initComponents();
    this.reminderId = reminderId;
    this.addMode = false;

    configureViewMode();
    loadReminderDetails();
   

    setLocationRelativeTo(parent);
   
}
    private void configureAddMode() {

    lbltitle.setText("Create Medicine Reminder");

    lblreminderid.setVisible(false);
    lblreminderidvalue.setVisible(false);

    lblstatus.setVisible(false);
    lblstatusvalue.setVisible(false);

    lbldoctorinformation2.setVisible(false);
    lblnotificationstatus.setVisible(false);
    lblnotificationstatusvalue.setVisible(false);
    lbldosagestatus.setVisible(false);
    lbldosagestatusvalue.setVisible(false);

    lblsnooze.setVisible(false);
    cmbsnooze.setVisible(false);

    btnsave.setVisible(true);

    btnsendtonurse.setVisible(false);
    btnsnooze.setVisible(false);
    lblcompleted.setVisible(false);
    lblskipped.setVisible(false);

    txtmedicine.setEditable(true);
    txtdosage.setEditable(true);
    txtscheduleddate.setEditable(true);
    txtscheduledtime.setEditable(true);
    txtintervalhours.setEditable(true);
}
private void loadPrescriptionDetails() {

    Prescription prescription =
            prescriptionDao.findByPrescriptionId(prescriptionId);

    if (prescription == null) {

        JOptionPane.showMessageDialog(
                this,
                "Prescription not found."
        );

        dispose();
        return;
    }

    if (prescription.getDoctorId() != doctorId) {

        JOptionPane.showMessageDialog(
                this,
                "This prescription does not belong to this doctor."
        );

        dispose();
        return;
    }

    Patient patient =
            patientDao.findByPatientId(prescription.getPatientId());

    Doctor doctor =
            doctorDao.findByDoctorId(prescription.getDoctorId());

    if (patient == null || doctor == null) {

        JOptionPane.showMessageDialog(
                this,
                "Patient or Doctor details not found."
        );

        dispose();
        return;
    }

    lblpatientidvalue.setText(
            String.valueOf(patient.getPatientId())
    );

    lblpatientnamevalue.setText(
            patient.getFullName()
    );

    lbldoctoridvalue.setText(
            String.valueOf(doctor.getDoctorId())
    );

    lbldoctornamevalue.setText(
            doctor.getDoctorName()
    );

    lblreminderidvalue.setText("-");
}
private void configureViewMode() {

    lbltitle.setText("Medicine Reminder Details");

    txtmedicine.setEditable(false);
    txtdosage.setEditable(false);
    txtscheduleddate.setEditable(false);
    txtscheduledtime.setEditable(false);
    txtintervalhours.setEditable(false);

    btnsave.setVisible(false);

    lblcompleted.setVisible(false);
    lblskipped.setVisible(false);
}
private void loadReminderDetails() {

    MedicineReminder reminder =
            reminderDao.findByReminderId(reminderId);

    if (reminder == null) {

        JOptionPane.showMessageDialog(
                this,
                "Medicine reminder not found."
        );

        dispose();
        return;
    }

    Prescription prescription =
            prescriptionDao.findByPrescriptionId(
                    reminder.getPrescriptionId()
            );

    Patient patient =
            patientDao.findByPatientId(reminder.getPatientId());

    if (prescription == null || patient == null) {

        JOptionPane.showMessageDialog(
                this,
                "Patient or Prescription details not found."
        );

        dispose();
        return;
    }

    Doctor doctor =
            doctorDao.findByDoctorId(prescription.getDoctorId());

    if (doctor == null) {

        JOptionPane.showMessageDialog(
                this,
                "Doctor details not found."
        );

        dispose();
        return;
    }

    lblpatientidvalue.setText(
            String.valueOf(patient.getPatientId())
    );

    lblpatientnamevalue.setText(
            patient.getFullName()
    );

    lbldoctoridvalue.setText(
            String.valueOf(doctor.getDoctorId())
    );

    lbldoctornamevalue.setText(
            doctor.getDoctorName()
    );
    lblreminderidvalue.setText(
            String.valueOf(reminder.getReminderId())
    );

    txtmedicine.setText(reminder.getMedicineName());
    txtdosage.setText(reminder.getDosage());

    if (reminder.getScheduledAt() != null) {

        txtscheduleddate.setText(
                reminder.getScheduledAt().toLocalDate().format(DATE_FORMAT)
        );

        txtscheduledtime.setText(
                reminder.getScheduledAt().toLocalTime().format(TIME_FORMAT)
        );
    }

    txtintervalhours.setText(
            String.valueOf(reminder.getIntervalHours())
    );

    lblstatusvalue.setText(reminder.getStatus());

    loadNotificationAndDoseStatus();

    updateViewButtons(reminder);
}
private void loadNotificationAndDoseStatus() {

    List<MedicineReminderNotification> notifications =
            notificationDao.findByReminderId(reminderId);

    List<MedicineDoseHistory> histories =
            historyDao.findByReminderId(reminderId);

    String notificationStatus = "Not Sent";
    String doseStatus = "Not Administered";

    if (!notifications.isEmpty()) {

        MedicineReminderNotification latestNotification = notifications.get(0);
        notificationStatus = latestNotification.getStatus();
    }

    if (!histories.isEmpty()) {

        MedicineDoseHistory latestHistory =
                histories.get(histories.size() - 1);

        doseStatus = latestHistory.getStatus();
    }

    lblnotificationstatusvalue.setText(notificationStatus);
    lbldosagestatusvalue.setText(doseStatus);


    lblcompleted.setVisible(
            "Given".equalsIgnoreCase(doseStatus)
    );

    lblskipped.setVisible(
            "Skipped".equalsIgnoreCase(doseStatus)
    );

    lblcompleted.setText("Completed");
    lblskipped.setText("Skipped");

    lblcompleted.setEnabled(false);
    lblskipped.setEnabled(false);
}
  private void updateViewButtons(MedicineReminder reminder) {

    String status = reminder.getStatus();

    boolean activeReminder =
            "Pending".equalsIgnoreCase(status)
            || "Snoozed".equalsIgnoreCase(status);

    List<MedicineReminderNotification> notifications =
            notificationDao.findByReminderId(reminderId);

    boolean activeNotification = false;

    for (MedicineReminderNotification notification : notifications) {

        String notificationStatus = notification.getStatus();

       if ("Pending".equalsIgnoreCase(notificationStatus)
        || "Acknowledged".equalsIgnoreCase(notificationStatus)) {

    activeNotification = true;
    break;
}
    }

    btnsendtonurse.setVisible(
            activeReminder && !activeNotification
    );

    btnsnooze.setVisible(activeReminder);

    lblsnooze.setVisible(activeReminder);
    cmbsnooze.setVisible(activeReminder);

    btnsave.setVisible(false);
}
  private void updateNotificationToSnoozed() {

    List<MedicineReminderNotification> notifications =
            notificationDao.findByReminderId(reminderId);

    if (notifications == null || notifications.isEmpty()) {
        return;
    }

    // Latest notification first hoti hai.
    for (MedicineReminderNotification notification : notifications) {

        String status = notification.getStatus();

        if ("Pending".equalsIgnoreCase(status)
                || "Acknowledged".equalsIgnoreCase(status)) {

            notificationDao.updateStatus(
                    notification.getNotificationId(),
                    "Snoozed"
            );

            return;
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
        lblpatientinformation = new javax.swing.JLabel();
        lblskipped = new javax.swing.JLabel();
        lblpatientid = new javax.swing.JLabel();
        lblpatientidvalue = new javax.swing.JLabel();
        lblpatientname = new javax.swing.JLabel();
        lblpatientnamevalue = new javax.swing.JLabel();
        lbldoctorinformation = new javax.swing.JLabel();
        lbldoctorname = new javax.swing.JLabel();
        lbldoctornamevalue = new javax.swing.JLabel();
        lbldoctoridvalue = new javax.swing.JLabel();
        lbldoctorid = new javax.swing.JLabel();
        lbldoctorinformation1 = new javax.swing.JLabel();
        lblreminderid = new javax.swing.JLabel();
        lblreminderidvalue = new javax.swing.JLabel();
        lblmedicine = new javax.swing.JLabel();
        txtmedicine = new javax.swing.JTextField();
        lbldosage = new javax.swing.JLabel();
        txtdosage = new javax.swing.JTextField();
        lblscheduleddate = new javax.swing.JLabel();
        txtscheduleddate = new javax.swing.JTextField();
        lblscheduledtime = new javax.swing.JLabel();
        txtscheduledtime = new javax.swing.JTextField();
        lblintervalhours = new javax.swing.JLabel();
        txtintervalhours = new javax.swing.JTextField();
        lblstatus = new javax.swing.JLabel();
        lblstatusvalue = new javax.swing.JLabel();
        lbldoctorinformation2 = new javax.swing.JLabel();
        lblnotificationstatus = new javax.swing.JLabel();
        lblnotificationstatusvalue = new javax.swing.JLabel();
        lbldosagestatus = new javax.swing.JLabel();
        lbldosagestatusvalue = new javax.swing.JLabel();
        lblsnooze = new javax.swing.JLabel();
        cmbsnooze = new javax.swing.JComboBox<>();
        btnsave = new javax.swing.JButton();
        btnsendtonurse = new javax.swing.JButton();
        btnsnooze = new javax.swing.JButton();
        lblcompleted = new javax.swing.JLabel();
        btnback = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lbltitle.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        lbltitle.setText("Medicine Reminder Details");

        lblpatientinformation.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpatientinformation.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpatientinformation.setText("Patient Information");

        lblskipped.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblskipped.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblskipped.setText("Skipped");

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

        lbldoctorinformation.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctorinformation.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctorinformation.setText("Doctor Information");

        lbldoctorname.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctorname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctorname.setText("Doctor Name");

        lbldoctornamevalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctornamevalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctornamevalue.setText("-");

        lbldoctoridvalue.setText("Doctor id");

        lbldoctorid.setText("Doctor id:");

        lbldoctorinformation1.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctorinformation1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctorinformation1.setText("Reminder Details");

        lblreminderid.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblreminderid.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblreminderid.setText("Reminder Id");

        lblreminderidvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblreminderidvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblreminderidvalue.setText(" Id");

        lblmedicine.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblmedicine.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblmedicine.setText("Medicine");

        txtmedicine.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N

        lbldosage.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldosage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldosage.setText("Dosage");

        txtdosage.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N

        lblscheduleddate.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblscheduleddate.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblscheduleddate.setText("Scheduled Date");

        txtscheduleddate.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtscheduleddate.addActionListener(this::txtscheduleddateActionPerformed);

        lblscheduledtime.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblscheduledtime.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblscheduledtime.setText("Scheduled Time");

        txtscheduledtime.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N

        lblintervalhours.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblintervalhours.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblintervalhours.setText("Interval Hours");

        txtintervalhours.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N

        lblstatus.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblstatus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblstatus.setText("Status");

        lblstatusvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblstatusvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblstatusvalue.setText("-");

        lbldoctorinformation2.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctorinformation2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctorinformation2.setText("Nurse Notification");

        lblnotificationstatus.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblnotificationstatus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblnotificationstatus.setText("Notification Status");

        lblnotificationstatusvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblnotificationstatusvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblnotificationstatusvalue.setText("-");

        lbldosagestatus.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldosagestatus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldosagestatus.setText("Dosage Status");

        lbldosagestatusvalue.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldosagestatusvalue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldosagestatusvalue.setText("-");

        lblsnooze.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblsnooze.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblsnooze.setText("Snooze");

        cmbsnooze.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        cmbsnooze.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "5 minutes", "10 minutes" }));

        btnsave.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnsave.setText("Save");
        btnsave.addActionListener(this::btnsaveActionPerformed);

        btnsendtonurse.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnsendtonurse.setText("Send To Nurse");
        btnsendtonurse.addActionListener(this::btnsendtonurseActionPerformed);

        btnsnooze.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnsnooze.setText("Snooze");
        btnsnooze.addActionListener(this::btnsnoozeActionPerformed);

        lblcompleted.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblcompleted.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblcompleted.setText("Completed");

        btnback.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnback.setText("Back");
        btnback.addActionListener(this::btnbackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblpatientid)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbldoctorname)
                                    .addComponent(lblpatientname))
                                .addGap(84, 84, 84))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbldoctorid)
                                .addGap(47, 47, 47)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbldoctoridvalue)
                                    .addComponent(lblpatientidvalue))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbldoctornamevalue, javax.swing.GroupLayout.PREFERRED_SIZE, 4, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblpatientnamevalue)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblreminderid)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(99, 99, 99)
                                .addComponent(lblreminderidvalue))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblscheduleddate)
                                    .addComponent(lblstatus)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblnotificationstatus)
                                        .addGap(18, 18, 18)
                                        .addComponent(lblnotificationstatusvalue)))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblstatusvalue)
                                    .addComponent(txtscheduleddate, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblsnooze)
                                .addGap(74, 74, 74)
                                .addComponent(cmbsnooze, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblmedicine)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtmedicine, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblscheduledtime)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtscheduledtime, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(30, 30, 30)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lbldosage)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtdosage, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblintervalhours)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtintervalhours, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbldosagestatus)
                                .addGap(18, 18, 18)
                                .addComponent(lbldosagestatusvalue)
                                .addGap(96, 96, 96))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lbldoctorinformation)
                                    .addComponent(lblpatientinformation)
                                    .addComponent(lbldoctorinformation1))
                                .addGap(205, 205, 205))
                            .addComponent(btnback, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addGap(102, 102, 102))
            .addGroup(layout.createSequentialGroup()
                .addGap(249, 249, 249)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnsnooze)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lbltitle)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(297, 297, 297)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnsendtonurse)
                            .addComponent(lbldoctorinformation2)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(306, 306, 306)
                        .addComponent(btnsave))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(260, 260, 260)
                        .addComponent(lblcompleted)
                        .addGap(74, 74, 74)
                        .addComponent(lblskipped)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbltitle)
                    .addComponent(btnback))
                .addGap(18, 18, 18)
                .addComponent(lblpatientinformation, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblpatientid, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblpatientidvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblpatientname, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblpatientnamevalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lbldoctorinformation, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbldoctoridvalue)
                        .addComponent(lbldoctorid))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbldoctorname, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbldoctornamevalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addComponent(lbldoctorinformation1, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblreminderid, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblreminderidvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblmedicine, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtmedicine, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbldosage, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtdosage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblscheduleddate, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtscheduleddate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblscheduledtime, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtscheduledtime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblintervalhours, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtintervalhours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblstatusvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbldoctorinformation2, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblnotificationstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblnotificationstatusvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbldosagestatus, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbldosagestatusvalue, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnsendtonurse)
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblsnooze, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbsnooze, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnsnooze))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblcompleted, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblskipped))
                .addGap(29, 29, 29)
                .addComponent(btnsave)
                .addGap(48, 48, 48))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtscheduleddateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtscheduleddateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtscheduleddateActionPerformed

    private void btnsendtonurseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsendtonurseActionPerformed
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Send this medicine administration request to Nurse?",
            "Send To Nurse",
            JOptionPane.YES_NO_OPTION
    );

    if (choice != JOptionPane.YES_OPTION) {
        return;
    }

    boolean sent =
            notificationDao.sendNotification(reminderId);

    if (sent) {

        JOptionPane.showMessageDialog(
                this,
                "Medicine request sent to Nurse successfully."
        );

        loadNotificationAndDoseStatus();

        MedicineReminder reminder =
                reminderDao.findByReminderId(reminderId);

        if (reminder != null) {
            updateViewButtons(reminder);
        }

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Unable to send request. Check reminder status."
        );
    }
    }//GEN-LAST:event_btnsendtonurseActionPerformed

    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveActionPerformed
        try {

        String medicine = txtmedicine.getText().trim();
        String dosage = txtdosage.getText().trim();

        String dateText = txtscheduleddate.getText().trim();
        String timeText = txtscheduledtime.getText().trim();

        String intervalText = txtintervalhours.getText().trim();

        if (medicine.isEmpty()
                || dosage.isEmpty()
                || dateText.isEmpty()
                || timeText.isEmpty()
                || intervalText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all reminder details."
            );

            return;
        }

        LocalDate date =
                LocalDate.parse(dateText, DATE_FORMAT);

        LocalTime time =
                LocalTime.parse(timeText, TIME_FORMAT);

        int interval = Integer.parseInt(intervalText);

        if (interval <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Interval hours must be greater than zero."
            );

            return;
        }

        LocalDateTime scheduledAt =
                LocalDateTime.of(date, time);

        if (!scheduledAt.isAfter(LocalDateTime.now())) {

            JOptionPane.showMessageDialog(
                    this,
                    "Scheduled date and time must be in the future."
            );

            return;
        }

        Prescription prescription =
                prescriptionDao.findByPrescriptionId(prescriptionId);

        if (prescription == null) {
            JOptionPane.showMessageDialog(this, "Prescription not found.");
            return;
        }

        MedicineReminder reminder = new MedicineReminder(
                0,
                prescription.getPatientId(),
                prescriptionId,
                medicine,
                dosage,
                scheduledAt,
                interval,
                null,
                "Pending"
        );

        boolean saved = reminderDao.addReminder(reminder);

        if (saved) {

            JOptionPane.showMessageDialog(
                    this,
                    "Medicine reminder created successfully.\nReminder ID: "
                    + reminder.getReminderId()
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save medicine reminder."
            );
        }

    } catch (DateTimeParseException e) {

        JOptionPane.showMessageDialog(
                this,
                "Invalid date or time.\nDate: dd-MM-yyyy\nTime: HH:mm"
        );

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Interval Hours must be a valid number."
        );
    }
    }//GEN-LAST:event_btnsaveActionPerformed

    private void btnsnoozeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsnoozeActionPerformed
          String selected =
            (String) cmbsnooze.getSelectedItem();

    if (selected == null) {
        return;
    }

    int minutes = selected.equals("5 minutes") ? 5 : 10;

    int choice = JOptionPane.showConfirmDialog(
            this,
            "Snooze this reminder for " + minutes + " minutes?",
            "Snooze Reminder",
            JOptionPane.YES_NO_OPTION
    );

    if (choice != JOptionPane.YES_OPTION) {
        return;
    }

    boolean snoozed =
            reminderDao.snoozedReminder(reminderId, minutes);

    if (snoozed) {
         updateNotificationToSnoozed();
        JOptionPane.showMessageDialog(
                this,
                "Reminder snoozed for " + minutes + " minutes."
        );

        MedicineReminder reminder =
                reminderDao.findByReminderId(reminderId);

        if (reminder != null) {
            lblstatusvalue.setText(reminder.getStatus());
            updateViewButtons(reminder);
        }

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Unable to snooze reminder."
        );
    }

    }//GEN-LAST:event_btnsnoozeActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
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

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                ReminderPopupDialog dialog = new ReminderPopupDialog(new javax.swing.JFrame(), true,1);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnsave;
    private javax.swing.JButton btnsendtonurse;
    private javax.swing.JButton btnsnooze;
    private javax.swing.JComboBox<String> cmbsnooze;
    private javax.swing.JLabel lblcompleted;
    private javax.swing.JLabel lbldoctorid;
    private javax.swing.JLabel lbldoctoridvalue;
    private javax.swing.JLabel lbldoctorinformation;
    private javax.swing.JLabel lbldoctorinformation1;
    private javax.swing.JLabel lbldoctorinformation2;
    private javax.swing.JLabel lbldoctorname;
    private javax.swing.JLabel lbldoctornamevalue;
    private javax.swing.JLabel lbldosage;
    private javax.swing.JLabel lbldosagestatus;
    private javax.swing.JLabel lbldosagestatusvalue;
    private javax.swing.JLabel lblintervalhours;
    private javax.swing.JLabel lblmedicine;
    private javax.swing.JLabel lblnotificationstatus;
    private javax.swing.JLabel lblnotificationstatusvalue;
    private javax.swing.JLabel lblpatientid;
    private javax.swing.JLabel lblpatientidvalue;
    private javax.swing.JLabel lblpatientinformation;
    private javax.swing.JLabel lblpatientname;
    private javax.swing.JLabel lblpatientnamevalue;
    private javax.swing.JLabel lblreminderid;
    private javax.swing.JLabel lblreminderidvalue;
    private javax.swing.JLabel lblscheduleddate;
    private javax.swing.JLabel lblscheduledtime;
    private javax.swing.JLabel lblskipped;
    private javax.swing.JLabel lblsnooze;
    private javax.swing.JLabel lblstatus;
    private javax.swing.JLabel lblstatusvalue;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JTextField txtdosage;
    private javax.swing.JTextField txtintervalhours;
    private javax.swing.JTextField txtmedicine;
    private javax.swing.JTextField txtscheduleddate;
    private javax.swing.JTextField txtscheduledtime;
    // End of variables declaration//GEN-END:variables
}
