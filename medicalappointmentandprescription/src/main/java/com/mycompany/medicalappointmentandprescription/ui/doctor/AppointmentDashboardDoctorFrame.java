/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.medicalappointmentandprescription.ui.doctor;
import com.mycompany.medicalappointmentandprescription.dao.AppointmentDao;
import com.mycompany.medicalappointmentandprescription.dao.DoctorDao;
import com.mycompany.medicalappointmentandprescription.dao.PatientDao;

import com.mycompany.medicalappointmentandprescription.models.Appointment;
import com.mycompany.medicalappointmentandprescription.models.Doctor;
import com.mycompany.medicalappointmentandprescription.models.Patient;
import com.mycompany.medicalappointmentandprescription.ui.auth.LoginFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
/**
 *
 * @author ranbi
 */
public class AppointmentDashboardDoctorFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AppointmentDashboardDoctorFrame.class.getName());
    private final int doctorId;
    private final AppointmentDao appointmentDao = new AppointmentDao();
    private final DoctorDao doctorDao = new DoctorDao();
    private final PatientDao patientDao = new PatientDao();

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    /**
     * Creates new form AppointmentDashboardDoctorFrame
     */
    public AppointmentDashboardDoctorFrame(int doctorId) {
        initComponents();
        this.doctorId = doctorId;
         setLocationRelativeTo(null);

         loadDoctorDetails();
         loadDashboardData();
    }
    private void loadDoctorDetails() {

    Doctor doctor = doctorDao.findByDoctorId(doctorId);

    if (doctor == null) {

        JOptionPane.showMessageDialog(
                this,
                "Doctor details not found.",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );

        return;
    }

    lbldoctorname.setText(doctor.getDoctorName());
}
    private void loadDashboardData() {

    List<Appointment> appointments =
            appointmentDao.findByDoctorId(doctorId);

    LocalDate today = LocalDate.now();

    int totalCount = appointments.size();
    int todayCount = 0;
    int upcomingCount = 0;
    int pendingCount = 0;


    DefaultTableModel todayModel =
            new DefaultTableModel(
                    new Object[]{
                        "Appointment Id",
                        "Patient Name",
                        "Time",
                        "Status",
                        "Action"
                    }, 0
            ) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return column == 4;
                }
            };

    DefaultTableModel upcomingModel =
            new DefaultTableModel(
                    new Object[]{
                        "Appointment Id",
                        "Patient Name",
                        "Date",
                        "Time",
                        "Status",
                        "Action"
                    }, 0
            ) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return column == 5;
                }
            };

    for (Appointment appointment : appointments) {

        LocalDate appointmentDate =
                appointment.getAppointmentDate();

        String status = appointment.getStatus();

        if (status == null) {
            status = "";
        }

        Patient patient =
                patientDao.findByPatientId(
                        appointment.getPatientId()
                );

        String patientName = patient != null
                ? patient.getFullName()
                : "Unknown Patient";


        if (status.equalsIgnoreCase("Pending")) {
            pendingCount++;
        }


        if (appointmentDate.equals(today)) {

            todayCount++;

            Object[] todayRow = {
                appointment.getAppointmentId(),
                patientName,
                appointment.getAppointmentTime(),
                status,
                "Manage"
            };

            todayModel.addRow(todayRow);
        }

        else if (appointmentDate.isAfter(today)) {

            upcomingCount++;

            Object[] upcomingRow = {
                appointment.getAppointmentId(),
                patientName,
                appointmentDate.format(dateFormatter),
                appointment.getAppointmentTime(),
                status,
                "Manage"
            };

            upcomingModel.addRow(upcomingRow);
        }
    }
   tbltodayappointment.setModel(todayModel);
tblupcomingappointment.setModel(upcomingModel);

    lbltotalappointmentnumber.setText(
            String.valueOf(totalCount)
    );

    lbltodayappointmentnumber.setText(
            String.valueOf(todayCount)
    );

    lblupcomingappointmentnumber.setText(
            String.valueOf(upcomingCount)
    );

    lblpendingappointmentnumber.setText(
            String.valueOf(pendingCount)
    );


TableColumn todayActionColumn =
        tbltodayappointment.getColumnModel().getColumn(4);

todayActionColumn.setCellRenderer(
        new ManageButtonRenderer()
);

todayActionColumn.setCellEditor(
        new ManageButtonEditor(true)
);


TableColumn upcomingActionColumn =
        tblupcomingappointment.getColumnModel().getColumn(5);

upcomingActionColumn.setCellRenderer(
        new ManageButtonRenderer()
);

upcomingActionColumn.setCellEditor(
        new ManageButtonEditor(false)
);
      btnrefresh.setText("↻ Refresh");
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblsystemtitle = new javax.swing.JLabel();
        lbltitle = new javax.swing.JLabel();
        lblwelcome = new javax.swing.JLabel();
        lbldoctorname = new javax.swing.JLabel();
        lblsubtitle = new javax.swing.JLabel();
        lblappointmentoverview = new javax.swing.JLabel();
        totalappointment = new javax.swing.JPanel();
        lbltotalappointment = new javax.swing.JLabel();
        lbltotalappointmentnumber = new javax.swing.JLabel();
        todayappointment = new javax.swing.JPanel();
        lbltodayappointmentnumber = new javax.swing.JLabel();
        lbltodayappointment = new javax.swing.JLabel();
        upcomingappointment = new javax.swing.JPanel();
        lblupcomingappointment = new javax.swing.JLabel();
        lblupcomingappointmentnumber = new javax.swing.JLabel();
        pendingappointment = new javax.swing.JPanel();
        lblpendingfollowsups = new javax.swing.JLabel();
        lblpendingappointmentnumber = new javax.swing.JLabel();
        lbltodayappointmentheading = new javax.swing.JLabel();
        sptodayappointment = new javax.swing.JScrollPane();
        tbltodayappointment = new javax.swing.JTable();
        lblupcomingappointmentheading = new javax.swing.JLabel();
        spupcomingappointment = new javax.swing.JScrollPane();
        tblupcomingappointment = new javax.swing.JTable();
        lblquickaction1 = new javax.swing.JLabel();
        btnlogout = new javax.swing.JButton();
        btnrefresh = new javax.swing.JButton();
        btnmanageprescription = new javax.swing.JButton();
        btndoctoravailabilty = new javax.swing.JButton();
        btnclinicalhistory = new javax.swing.JButton();
        btnreport = new javax.swing.JButton();
        btnreminderlist = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        lblsystemtitle.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        lblsystemtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblsystemtitle.setText("Medical Appointment & Prescription System");

        lbltitle.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbltitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltitle.setText("Doctor Dashboard");

        lblwelcome.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblwelcome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblwelcome.setText("Welcome,");

        lbldoctorname.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbldoctorname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbldoctorname.setText("Doctor's Name");

        lblsubtitle.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblsubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblsubtitle.setText("Overview of appointments, patients and daily activities ");

        lblappointmentoverview.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblappointmentoverview.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblappointmentoverview.setText("Appointment Overview");

        totalappointment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lbltotalappointment.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbltotalappointment.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltotalappointment.setText("Total Appointment ");

        lbltotalappointmentnumber.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbltotalappointmentnumber.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltotalappointmentnumber.setText("00");

        javax.swing.GroupLayout totalappointmentLayout = new javax.swing.GroupLayout(totalappointment);
        totalappointment.setLayout(totalappointmentLayout);
        totalappointmentLayout.setHorizontalGroup(
            totalappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(totalappointmentLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(totalappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbltotalappointment)
                    .addGroup(totalappointmentLayout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(lbltotalappointmentnumber)))
                .addContainerGap())
        );
        totalappointmentLayout.setVerticalGroup(
            totalappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(totalappointmentLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lbltotalappointment)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbltotalappointmentnumber)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        todayappointment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lbltodayappointmentnumber.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbltodayappointmentnumber.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltodayappointmentnumber.setText("00");

        lbltodayappointment.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lbltodayappointment.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltodayappointment.setText("Today's Appointment ");

        javax.swing.GroupLayout todayappointmentLayout = new javax.swing.GroupLayout(todayappointment);
        todayappointment.setLayout(todayappointmentLayout);
        todayappointmentLayout.setHorizontalGroup(
            todayappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(todayappointmentLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(todayappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, todayappointmentLayout.createSequentialGroup()
                        .addComponent(lbltodayappointmentnumber)
                        .addGap(67, 67, 67))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, todayappointmentLayout.createSequentialGroup()
                        .addComponent(lbltodayappointment)
                        .addContainerGap())))
        );
        todayappointmentLayout.setVerticalGroup(
            todayappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(todayappointmentLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lbltodayappointment)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbltodayappointmentnumber)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        upcomingappointment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblupcomingappointment.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblupcomingappointment.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblupcomingappointment.setText("Upcoming Appointment ");

        lblupcomingappointmentnumber.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblupcomingappointmentnumber.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblupcomingappointmentnumber.setText("00");

        javax.swing.GroupLayout upcomingappointmentLayout = new javax.swing.GroupLayout(upcomingappointment);
        upcomingappointment.setLayout(upcomingappointmentLayout);
        upcomingappointmentLayout.setHorizontalGroup(
            upcomingappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(upcomingappointmentLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addComponent(lblupcomingappointment)
                .addContainerGap())
            .addGroup(upcomingappointmentLayout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(lblupcomingappointmentnumber)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        upcomingappointmentLayout.setVerticalGroup(
            upcomingappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(upcomingappointmentLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblupcomingappointment)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblupcomingappointmentnumber)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        pendingappointment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblpendingfollowsups.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpendingfollowsups.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpendingfollowsups.setText("Pending Appointment");

        lblpendingappointmentnumber.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblpendingappointmentnumber.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblpendingappointmentnumber.setText("00");

        javax.swing.GroupLayout pendingappointmentLayout = new javax.swing.GroupLayout(pendingappointment);
        pendingappointment.setLayout(pendingappointmentLayout);
        pendingappointmentLayout.setHorizontalGroup(
            pendingappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pendingappointmentLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblpendingfollowsups)
                .addContainerGap())
            .addGroup(pendingappointmentLayout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(lblpendingappointmentnumber)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pendingappointmentLayout.setVerticalGroup(
            pendingappointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pendingappointmentLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblpendingfollowsups)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblpendingappointmentnumber)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        lbltodayappointmentheading.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbltodayappointmentheading.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbltodayappointmentheading.setText("Today's Appointment ");

        tbltodayappointment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tbltodayappointment.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        tbltodayappointment.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Appointment Id", "Patient Name", "Time", "Status", "Action"
            }
        ));
        sptodayappointment.setViewportView(tbltodayappointment);

        lblupcomingappointmentheading.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblupcomingappointmentheading.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblupcomingappointmentheading.setText("Upcoming Appointment ");

        tblupcomingappointment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblupcomingappointment.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        tblupcomingappointment.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Appointment Id", "Patient Name", "Date", "Time", "Status", "Action"
            }
        ));
        spupcomingappointment.setViewportView(tblupcomingappointment);

        lblquickaction1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblquickaction1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblquickaction1.setText("Quick Action");

        btnlogout.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnlogout.setText("Logout");
        btnlogout.addActionListener(this::btnlogoutActionPerformed);

        btnrefresh.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnrefresh.setText("Refresh");
        btnrefresh.addActionListener(this::btnrefreshActionPerformed);

        btnmanageprescription.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnmanageprescription.setText("Manage Prescription");
        btnmanageprescription.addActionListener(this::btnmanageprescriptionActionPerformed);

        btndoctoravailabilty.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btndoctoravailabilty.setText("Doctor Availabilty");
        btndoctoravailabilty.addActionListener(this::btndoctoravailabiltyActionPerformed);

        btnclinicalhistory.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnclinicalhistory.setText("Clinical History");
        btnclinicalhistory.addActionListener(this::btnclinicalhistoryActionPerformed);

        btnreport.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnreport.setText("Report");
        btnreport.addActionListener(this::btnreportActionPerformed);

        btnreminderlist.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnreminderlist.setText("Reminder List");
        btnreminderlist.addActionListener(this::btnreminderlistActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(203, 203, 203)
                .addComponent(lblsubtitle)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblsystemtitle)
                        .addGap(61, 61, 61))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lbltitle)
                        .addGap(169, 169, 169)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnlogout)
                    .addComponent(btnrefresh))
                .addGap(32, 32, 32))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbltodayappointmentheading)
                            .addComponent(lblupcomingappointmentheading)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(spupcomingappointment, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(sptodayappointment, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 630, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblappointmentoverview)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(totalappointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(todayappointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(upcomingappointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(pendingappointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblwelcome)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lbldoctorname))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblquickaction1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(82, 82, 82)
                .addComponent(btndoctoravailabilty)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnmanageprescription)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnclinicalhistory)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnreminderlist)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnreport)
                .addGap(56, 56, 56))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblsystemtitle)
                    .addComponent(btnlogout))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbltitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblwelcome)
                            .addComponent(lbldoctorname)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(btnrefresh)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblsubtitle)
                .addGap(18, 18, 18)
                .addComponent(lblappointmentoverview)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(totalappointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(todayappointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(upcomingappointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pendingappointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbltodayappointmentheading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sptodayappointment, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblupcomingappointmentheading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(spupcomingappointment, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblquickaction1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btndoctoravailabilty)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnmanageprescription)
                        .addComponent(btnclinicalhistory)
                        .addComponent(btnreport)
                        .addComponent(btnreminderlist)))
                .addContainerGap(58, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnlogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogoutActionPerformed
       int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Logout Confirmation",
            JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {

        new LoginFrame().setVisible(true);
        this.dispose();
    }
    }//GEN-LAST:event_btnlogoutActionPerformed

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

            loadDoctorDetails();
            loadDashboardData();

            btnrefresh.setText("↻ Refresh");
            btnrefresh.setEnabled(true);
        }
    };

    worker.execute();
    }//GEN-LAST:event_btnrefreshActionPerformed
  private void openManageAppointment(
        int appointmentId,
        boolean showFollowUp) {

    ManageAppointmentsDoctorFrame frame =
            new ManageAppointmentsDoctorFrame(
                    this,
                    appointmentId,
                    showFollowUp
            );

    frame.setLocationRelativeTo(this);
    frame.setVisible(true);
}
    private void btnmanageprescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmanageprescriptionActionPerformed
         ManagePrescriptionFrame frame =
            new ManagePrescriptionFrame(this,doctorId);

    frame.setLocationRelativeTo(this);
    frame.setVisible(true);
    }//GEN-LAST:event_btnmanageprescriptionActionPerformed

    private void btndoctoravailabiltyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndoctoravailabiltyActionPerformed
         DoctorAvailabilityFrame frame =
            new DoctorAvailabilityFrame(this,doctorId);

    frame.setLocationRelativeTo(this);
    frame.setVisible(true);
    }//GEN-LAST:event_btndoctoravailabiltyActionPerformed

    private void btnclinicalhistoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclinicalhistoryActionPerformed
        PatientHistoryDoctorFrame frame =
            new PatientHistoryDoctorFrame(this,doctorId);

    frame.setLocationRelativeTo(this);
    frame.setVisible(true);
    }//GEN-LAST:event_btnclinicalhistoryActionPerformed

    private void btnreportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnreportActionPerformed
    
    ReportDoctorFrame frame =
            new ReportDoctorFrame(this, doctorId);

    frame.setLocationRelativeTo(this);
    frame.setVisible(true);
       
    }//GEN-LAST:event_btnreportActionPerformed

    private void btnreminderlistActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnreminderlistActionPerformed
          ReminderListFrame frame =
            new ReminderListFrame(this,doctorId);

    frame.setLocationRelativeTo(this);
    frame.setVisible(true);
    }//GEN-LAST:event_btnreminderlistActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new AppointmentDashboardDoctorFrame(2).setVisible(true));
    }
private class ManageButtonRenderer extends JButton
        implements TableCellRenderer {

    public ManageButtonRenderer() {
        setText("Manage");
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

        setText(value == null ? "Manage" : value.toString());

        return this;
    }
}
private class ManageButtonEditor extends AbstractCellEditor
        implements TableCellEditor {

    private final JButton button;
    private int appointmentId;
    private final boolean showFollowUp;

    public ManageButtonEditor(boolean showFollowUp) {
        this.showFollowUp = showFollowUp; 
        button = new JButton("Manage");
        
        button.addActionListener(e -> {

            fireEditingStopped();

            openManageAppointment(
                    appointmentId,
                    this.showFollowUp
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
                table.getModel()
                        .getValueAt(modelRow, 0)
                        .toString()
        );

        button.setText("Manage");

        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return "Manage";
    }
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnclinicalhistory;
    private javax.swing.JButton btndoctoravailabilty;
    private javax.swing.JButton btnlogout;
    private javax.swing.JButton btnmanageprescription;
    private javax.swing.JButton btnrefresh;
    private javax.swing.JButton btnreminderlist;
    private javax.swing.JButton btnreport;
    private javax.swing.JLabel lblappointmentoverview;
    private javax.swing.JLabel lbldoctorname;
    private javax.swing.JLabel lblpendingappointmentnumber;
    private javax.swing.JLabel lblpendingfollowsups;
    private javax.swing.JLabel lblquickaction1;
    private javax.swing.JLabel lblsubtitle;
    private javax.swing.JLabel lblsystemtitle;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JLabel lbltodayappointment;
    private javax.swing.JLabel lbltodayappointmentheading;
    private javax.swing.JLabel lbltodayappointmentnumber;
    private javax.swing.JLabel lbltotalappointment;
    private javax.swing.JLabel lbltotalappointmentnumber;
    private javax.swing.JLabel lblupcomingappointment;
    private javax.swing.JLabel lblupcomingappointmentheading;
    private javax.swing.JLabel lblupcomingappointmentnumber;
    private javax.swing.JLabel lblwelcome;
    private javax.swing.JPanel pendingappointment;
    private javax.swing.JScrollPane sptodayappointment;
    private javax.swing.JScrollPane spupcomingappointment;
    private javax.swing.JTable tbltodayappointment;
    private javax.swing.JTable tblupcomingappointment;
    private javax.swing.JPanel todayappointment;
    private javax.swing.JPanel totalappointment;
    private javax.swing.JPanel upcomingappointment;
    // End of variables declaration//GEN-END:variables
}
