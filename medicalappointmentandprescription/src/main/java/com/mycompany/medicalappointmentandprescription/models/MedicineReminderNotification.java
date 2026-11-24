package com.mycompany.medicalappointmentandprescription.models;

import java.time.LocalDateTime;

public class MedicineReminderNotification {

    private int notificationId;
    private int reminderId;
    private int patientId;
    private LocalDateTime sentAt;
    private String status;

    public MedicineReminderNotification() {
    }

    public MedicineReminderNotification(int notificationId, int reminderId,
            int patientId, LocalDateTime sentAt, String status) {

        this.notificationId = notificationId;
        this.reminderId = reminderId;
        this.patientId = patientId;
        this.sentAt = sentAt;
        this.status = status;
    }

    public int getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    public int getReminderId() {
        return reminderId;
    }

    public void setReminderId(int reminderId) {
        this.reminderId = reminderId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
