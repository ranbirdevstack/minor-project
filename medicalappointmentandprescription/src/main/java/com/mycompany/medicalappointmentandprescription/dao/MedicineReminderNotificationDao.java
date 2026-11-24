package com.mycompany.medicalappointmentandprescription.dao;

import com.mycompany.medicalappointmentandprescription.models.MedicineReminderNotification;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicineReminderNotificationDao {

    // Send administration request to Nurse
    public boolean sendNotification(int reminderId) {

        String sql = "INSERT INTO medicine_reminder_notifications "
                + "(reminder_id, patient_id, status) "
                + "SELECT reminder_id, patient_id, 'Pending' "
                + "FROM medicine_reminders WHERE reminder_id = ? "
                + "AND status IN ('Pending', 'Snoozed')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, reminderId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Find notification by ID
    public MedicineReminderNotification findByNotificationId(int notificationId) {

        String sql = "SELECT * FROM medicine_reminder_notifications "
                + "WHERE notification_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapNotification(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Find all notifications
    public List<MedicineReminderNotification> findAll() {

        List<MedicineReminderNotification> notifications = new ArrayList<>();

        String sql = "SELECT * FROM medicine_reminder_notifications "
                + "ORDER BY sent_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                notifications.add(mapNotification(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return notifications;
    }

    // Find notifications by Reminder ID
    public List<MedicineReminderNotification> findByReminderId(int reminderId) {

        List<MedicineReminderNotification> notifications = new ArrayList<>();

        String sql = "SELECT * FROM medicine_reminder_notifications "
                + "WHERE reminder_id = ? ORDER BY sent_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, reminderId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    notifications.add(mapNotification(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return notifications;
    }

    // Find notifications by Patient ID
    public List<MedicineReminderNotification> findByPatientId(int patientId) {

        List<MedicineReminderNotification> notifications = new ArrayList<>();

        String sql = "SELECT * FROM medicine_reminder_notifications "
                + "WHERE patient_id = ? ORDER BY sent_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    notifications.add(mapNotification(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return notifications;
    }

    // Find notifications by Status
    public List<MedicineReminderNotification> findByStatus(String status) {

        List<MedicineReminderNotification> notifications = new ArrayList<>();

        String sql = "SELECT * FROM medicine_reminder_notifications "
                + "WHERE status = ? ORDER BY sent_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    notifications.add(mapNotification(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return notifications;
    }

    // Find Pending Notifications for Nurse
    public List<MedicineReminderNotification> findPendingNotifications() {

        return findByStatus("Pending");
    }

    // Update Notification Status
    public boolean updateStatus(int notificationId, String status) {

        if (!status.equals("Pending")
                && !status.equals("Acknowledged")
                && !status.equals("Completed")
                && !status.equals("Skipped")) {

            return false;
        }

        String sql = "UPDATE medicine_reminder_notifications "
                + "SET status = ? WHERE notification_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, notificationId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ResultSet to Model
    private MedicineReminderNotification mapNotification(ResultSet rs)
            throws SQLException {

        return new MedicineReminderNotification(
                rs.getInt("notification_id"),
                rs.getInt("reminder_id"),
                rs.getInt("patient_id"),
                rs.getTimestamp("sent_at").toLocalDateTime(),
                rs.getString("status")
        );
    }
}